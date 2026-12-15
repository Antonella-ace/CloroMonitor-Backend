package com.example.cloroapi;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner cargar(MedicionRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        new Medicion("Granja Norte", "Galpón 1", 0.8, "16-10-2026 09:30"),
                        new Medicion("Granja Norte", "Galpón 2", 0.4, "16-10-2026 09:32"),
                        new Medicion("Granja Sur", "Estanque", 2.4, "16-10-2026 09:35"),
                        new Medicion("Granja Sur", "Galpón 3", 1.1, "16-10-2026 09:40")
                ));
            }
        };
    }
}