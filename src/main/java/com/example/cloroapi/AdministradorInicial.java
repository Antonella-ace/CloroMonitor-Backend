package com.example.cloroapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdministradorInicial {

    @Bean
    CommandLineRunner crearAdministrador(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.nombre:}") String nombre,
            @Value("${app.admin.correo:}") String correo,
            @Value("${app.admin.password:}") String password) {

        return args -> {
            if (usuarioRepository.existsByRol(Usuario.Rol.ADMINISTRADOR)) {
                return;
            }

            if (nombre.isBlank() || correo.isBlank() || password.isBlank()) {
                return;
            }

            Usuario admin = new Usuario();
            admin.setNombre(nombre);
            admin.setCorreo(correo);
            admin.setPassword(passwordEncoder.encode(password));
            admin.setRol(Usuario.Rol.ADMINISTRADOR);

            usuarioRepository.save(admin);

            System.out.println("Administrador inicial creado correctamente.");
        };
    }
}