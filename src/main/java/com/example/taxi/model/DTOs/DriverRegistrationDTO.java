package com.example.taxi.model.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DriverRegistrationDTO {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String username;

    @NotBlank
    @Pattern(regexp = "^(\\+?7|8)7\\d{8}$")
    private String phoneNumber;

    @NotBlank
    @Size(min = 8, max = 16)
    private String password;
}
