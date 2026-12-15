package com.example.cloroapi;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistroRequest(
        @NotBlank
        @Size(min = 2, max = 80)
        String nombre,

        @NotBlank
        @Email
        String correo,

        @NotBlank
        @Size(min = 8, max = 100)
        String password
) {}