package com.example.cloroapi;

public record AuthResponse(
        String token,
        Long id,
        String nombre,
        String correo,
        String rol
) {}