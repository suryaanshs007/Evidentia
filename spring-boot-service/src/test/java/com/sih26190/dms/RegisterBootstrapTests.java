package com.sih26190.dms;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.sih26190.dms.controller.AuthController;
import com.sih26190.dms.dto.RegisterRequest;
import com.sih26190.dms.model.Role;
import com.sih26190.dms.repository.UserRepository;

/** The empty-database path, which the shared dev database can't exercise. */
class RegisterBootstrapTests {

    private final UserRepository users = mock(UserRepository.class);
    private final AuthController controller = new AuthController(users, mock(PasswordEncoder.class));

    private RegisterRequest request(Role role) {
        RegisterRequest request = new RegisterRequest();
        request.setUsername("first");
        request.setPassword("pw");
        request.setRole(role);
        return request;
    }

    @Test
    void firstAccountCanBeCreatedWithoutLoginWhenItIsAnAdmin() {
        when(users.count()).thenReturn(0L);
        when(users.findByUsername("first")).thenReturn(Optional.empty());

        assertEquals(200, controller.register(request(Role.ADMIN), null).getStatusCode().value());
        verify(users).save(any());
    }

    @Test
    void firstAccountMustBeAnAdmin() {
        when(users.count()).thenReturn(0L);

        assertEquals(400, controller.register(request(Role.OFFICER), null).getStatusCode().value());
        verify(users, never()).save(any());
    }

    @Test
    void onceUsersExistAnonymousIsRejected() {
        when(users.count()).thenReturn(1L);

        assertEquals(401, controller.register(request(Role.ADMIN), null).getStatusCode().value());
        verify(users, never()).save(any());
    }
}
