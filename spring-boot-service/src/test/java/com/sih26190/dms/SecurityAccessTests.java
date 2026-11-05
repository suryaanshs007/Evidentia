package com.sih26190.dms;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import com.sih26190.dms.model.Role;
import com.sih26190.dms.model.User;
import com.sih26190.dms.repository.UserRepository;

/**
 * Runs against the real security chain. Every test rolls back, so nothing is
 * left in the database. Needs local Postgres and Ganache, like contextLoads.
 */
@SpringBootTest
@Transactional
class SecurityAccessTests {

    private static final String PASSWORD = "test-password";
    private static final String ADMIN = "security-test-admin";
    private static final String OFFICER = "security-test-officer";
    private static final String NEW_USER = "security-test-new-user";
    private static final String HASH = "a".repeat(64);

    @Autowired private WebApplicationContext context;
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.webAppContextSetup(context).apply(springSecurity()).build();
        saveUser(ADMIN, Role.ADMIN);
        saveUser(OFFICER, Role.OFFICER);
    }

    private void saveUser(String username, Role role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(PASSWORD));
        user.setRole(role);
        userRepository.saveAndFlush(user);
    }

    private static String registerBody(String role) {
        return "{\"username\":\"" + NEW_USER + "\",\"password\":\"pw\",\"role\":\"" + role + "\"}";
    }

    @Test
    void anonymousCannotRegisterAnAdmin() throws Exception {
        mvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON).content(registerBody("ADMIN")))
                .andExpect(status().isUnauthorized());
        assertFalse(userRepository.findByUsername(NEW_USER).isPresent());
    }

    @Test
    void wrongPasswordCannotRegister() throws Exception {
        mvc.perform(post("/api/auth/register").with(httpBasic(ADMIN, "wrong"))
                        .contentType(MediaType.APPLICATION_JSON).content(registerBody("OFFICER")))
                .andExpect(status().isUnauthorized());
        assertFalse(userRepository.findByUsername(NEW_USER).isPresent());
    }

    @Test
    void officerCannotRegisterUsers() throws Exception {
        mvc.perform(post("/api/auth/register").with(httpBasic(OFFICER, PASSWORD))
                        .contentType(MediaType.APPLICATION_JSON).content(registerBody("ADMIN")))
                .andExpect(status().isForbidden());
        assertFalse(userRepository.findByUsername(NEW_USER).isPresent());
    }

    @Test
    void adminCanRegisterUsers() throws Exception {
        mvc.perform(post("/api/auth/register").with(httpBasic(ADMIN, PASSWORD))
                        .contentType(MediaType.APPLICATION_JSON).content(registerBody("OFFICER")))
                .andExpect(status().isOk());
        assertTrue(userRepository.findByUsername(NEW_USER).isPresent());
    }

    @Test
    void loginStaysOpenButChecksThePassword() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"" + ADMIN + "\",\"password\":\"" + PASSWORD + "\"}"))
                .andExpect(status().isOk());
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"" + ADMIN + "\",\"password\":\"wrong\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void candidateHashRequiresLoginAndValidInput() throws Exception {
        String valid = "{\"filename\":\"security-test.txt\",\"sha256Hash\":\"" + HASH + "\"}";

        mvc.perform(post("/api/documents/candidate-hash").contentType(MediaType.APPLICATION_JSON).content(valid))
                .andExpect(status().isUnauthorized());
        mvc.perform(post("/api/documents/candidate-hash").with(httpBasic(OFFICER, PASSWORD))
                        .contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(post("/api/documents/candidate-hash").with(httpBasic(OFFICER, PASSWORD))
                        .contentType(MediaType.APPLICATION_JSON).content(valid))
                .andExpect(status().isOk());
    }

    @Test
    void dataEndpointsRejectAnonymousAndEnforceRoles() throws Exception {
        for (String path : new String[] {"/api/documents", "/api/cases", "/api/audit-log"}) {
            mvc.perform(get(path)).andExpect(status().isUnauthorized());
        }
        mvc.perform(get("/api/cases").with(httpBasic(OFFICER, PASSWORD))).andExpect(status().isForbidden());
        mvc.perform(get("/api/audit-log").with(httpBasic(OFFICER, PASSWORD))).andExpect(status().isForbidden());
        mvc.perform(get("/api/cases").with(httpBasic(ADMIN, PASSWORD))).andExpect(status().isOk());
    }
}
