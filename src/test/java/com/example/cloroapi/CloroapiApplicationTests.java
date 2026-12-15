
package com.example.cloroapi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.boot.CommandLineRunner;

class CloroapiApplicationTests {

	private MedicionRepository repository;
	private MockMvc mockMvc;

	@BeforeEach
	void configurar() {
		repository = mock(MedicionRepository.class);

		MedicionController controller =
				new MedicionController(repository);

		mockMvc = MockMvcBuilders
				.standaloneSetup(controller)
				.build();
	}

	@Test
	void debeListarMediciones() throws Exception {
		Medicion medicion =
				new Medicion("Granja 1", "Piscina 1", 2.5, "2026-12-14");

		when(repository.findAllByOrderByIdDesc())
				.thenReturn(List.of(medicion));

		mockMvc.perform(get("/api/mediciones"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].granja").value("Granja 1"))
				.andExpect(jsonPath("$[0].punto").value("Piscina 1"));

		verify(repository).findAllByOrderByIdDesc();
	}

	@Test
	void debeCrearMedicion() throws Exception {
		when(repository.save(any(Medicion.class)))
				.thenAnswer(invocation -> invocation.getArgument(0));

		String json = """
                {
                    "id": 99,
                    "granja": "Granja 1",
                    "punto": "Piscina 1",
                    "nivelCloro": 2.5,
                    "actualizado": "2026-12-14",
                    "latitud": -33.69,
                    "longitud": -71.21,
                    "accionCorrectiva": false,
                    "observacion": "Medición normal"
                }
                """;

		mockMvc.perform(post("/api/mediciones")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isCreated());

		verify(repository).save(argThat(m -> m.getId() == null));
	}

	@Test
	void debeActualizarMedicion() throws Exception {
		Medicion existente =
				new Medicion("Granja antigua", "Punto antiguo", 1.0, "2026-12-13");

		when(repository.findById(1L))
				.thenReturn(Optional.of(existente));

		when(repository.save(any(Medicion.class)))
				.thenAnswer(invocation -> invocation.getArgument(0));

		String json = """
                {
                    "granja": "Granja nueva",
                    "punto": "Punto nuevo",
                    "nivelCloro": 3.0,
                    "actualizado": "2026-12-14",
                    "latitud": -33.69,
                    "longitud": -71.21,
                    "accionCorrectiva": true,
                    "observacion": "Se corrigió el nivel"
                }
                """;

		mockMvc.perform(put("/api/mediciones/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.granja").value("Granja nueva"))
				.andExpect(jsonPath("$.nivelCloro").value(3.0));

		verify(repository).save(existente);
	}

	@Test
	void debeRetornar404AlActualizarMedicionInexistente()
			throws Exception {

		when(repository.findById(99L))
				.thenReturn(Optional.empty());

		String json = """
                {
                    "granja": "Granja 1",
                    "punto": "Punto 1",
                    "nivelCloro": 2.5,
                    "actualizado": "2026-12-14"
                }
                """;

		mockMvc.perform(put("/api/mediciones/99")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isNotFound());

		verify(repository, never()).save(any(Medicion.class));
	}

	@Test
	void debeEliminarMedicion() throws Exception {
		Medicion existente =
				new Medicion("Granja 1", "Punto 1", 2.5, "2026-12-14");

		when(repository.findById(1L))
				.thenReturn(Optional.of(existente));

		mockMvc.perform(delete("/api/mediciones/1"))
				.andExpect(status().isNoContent());

		verify(repository).delete(existente);
	}

	@Test
	void debeRetornar404AlEliminarMedicionInexistente()
			throws Exception {

		when(repository.findById(99L))
				.thenReturn(Optional.empty());

		mockMvc.perform(delete("/api/mediciones/99"))
				.andExpect(status().isNotFound());

		verify(repository, never()).delete(any(Medicion.class));
	}
	@Test
	void debeCargarDatosInicialesCuandoLaBaseEstaVacia() throws Exception {
		DatosIniciales datosIniciales = new DatosIniciales();

		when(repository.count()).thenReturn(0L);

		CommandLineRunner runner = datosIniciales.cargar(repository);
		runner.run(new String[0]);

		verify(repository).saveAll(argThat(datos ->
				((List<?>) datos).size() == 4
		));
	}

	@Test
	void noDebeCargarDatosInicialesSiYaExistenRegistros() throws Exception {
		DatosIniciales datosIniciales = new DatosIniciales();

		when(repository.count()).thenReturn(5L);

		CommandLineRunner runner = datosIniciales.cargar(repository);
		runner.run(new String[0]);

		verify(repository, never()).saveAll(any());
	}
}
