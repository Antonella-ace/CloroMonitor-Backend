package com.example.cloroapi;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "mediciones")
@Getter @Setter @NoArgsConstructor
public class Medicion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String granja;
    @NotBlank private String punto;

    @NotNull
    @DecimalMin("0.0") @DecimalMax("5.0")
    private Double nivelCloro;

    @NotBlank private String actualizado;

    private Double latitud;
    private Double longitud;
    private boolean accionCorrectiva;

    @Column(length = 500)
    private String observacion = "";

    public Medicion(String granja, String punto, Double nivelCloro, String actualizado) {
        this.granja = granja;
        this.punto = punto;
        this.nivelCloro = nivelCloro;
        this.actualizado = actualizado;
    }
}