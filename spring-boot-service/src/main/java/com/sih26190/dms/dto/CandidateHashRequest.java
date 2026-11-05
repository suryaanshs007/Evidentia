package com.sih26190.dms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidateHashRequest {

    @NotBlank
    private String filename;

    @NotBlank
    @Pattern(regexp = "^[a-fA-F0-9]{64}$", message = "must be a hex SHA-256 hash")
    private String sha256Hash;

}
