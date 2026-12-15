
package com.example.cloroapi;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/mediciones")
public class MedicionController {

    private final MedicionRepository repository;

    public MedicionController(MedicionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Medicion> listar() {
        return repository.findAllByOrderByIdDesc();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medicion crear(@Valid @RequestBody Medicion medicion) {
        medicion.setId(null);
        return repository.save(medicion);
    }

    @PutMapping("/{id}")
    public Medicion actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Medicion datos
    ) {
        Medicion existente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Medición no encontrada"
                ));

        existente.setGranja(datos.getGranja());
        existente.setPunto(datos.getPunto());
        existente.setNivelCloro(datos.getNivelCloro());
        existente.setActualizado(datos.getActualizado());
        existente.setLatitud(datos.getLatitud());
        existente.setLongitud(datos.getLongitud());
        existente.setAccionCorrectiva(datos.isAccionCorrectiva());
        existente.setObservacion(datos.getObservacion());

        return repository.save(existente);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        Medicion existente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Medición no encontrada"
                ));

        repository.delete(existente);
    }
}
