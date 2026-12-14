package Q.Seizure.Wear.service;

import Q.Seizure.Wear.model.EventoCrisis;
import Q.Seizure.Wear.repository.EventoCrisisRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventoCrisisServiceTest {

    @Mock
    private EventoCrisisRepository repository;

    @InjectMocks
    private EventoCrisisService service;

    private EventoCrisis crearEvento(Long id, int duracion, String gravedad) {
        EventoCrisis evento = new EventoCrisis();
        evento.setId(id);
        evento.setFechaHora(LocalDateTime.of(2026, 12, 14, 3, 15));
        evento.setDuracion(duracion);
        evento.setGravedad(gravedad);
        return evento;
    }

    @Test
    @DisplayName("Listar devuelve todos los eventos guardados")
    void listar_conEventosGuardados_devuelveLaLista() {
        // Arrange
        List<EventoCrisis> eventos = List.of(crearEvento(1L, 30, "BAJA"), crearEvento(2L, 60, "ALTA"));
        when(repository.findAll()).thenReturn(eventos);

        // Act
        List<EventoCrisis> resultado = service.listar();

        // Assert
        assertEquals(2, resultado.size());
        verify(repository).findAll();
    }

    @Test
    @DisplayName("Listar devuelve una lista vacía si no hay eventos")
    void listar_sinEventos_devuelveListaVacia() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of());

        // Act
        List<EventoCrisis> resultado = service.listar();

        // Assert
        assertTrue(resultado.isEmpty());
    }

    @Test
    @DisplayName("Buscar por id devuelve el evento si existe")
    void buscarPorId_idExistente_devuelveElEvento() {
        // Arrange
        EventoCrisis evento = crearEvento(1L, 30, "BAJA");
        when(repository.findById(1L)).thenReturn(Optional.of(evento));

        // Act
        Optional<EventoCrisis> resultado = service.buscarPorId(1L);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());
    }

    @Test
    @DisplayName("Buscar por id devuelve vacío si el evento no existe")
    void buscarPorId_idInexistente_devuelveVacio() {
        // Arrange
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<EventoCrisis> resultado = service.buscarPorId(99L);

        // Assert
        assertTrue(resultado.isEmpty());
    }

    @Test
    @DisplayName("Guardar devuelve el evento guardado por el repositorio")
    void guardar_eventoValido_devuelveEventoGuardado() {
        // Arrange
        EventoCrisis evento = crearEvento(null, 45, "ALTA");
        EventoCrisis guardado = crearEvento(1L, 45, "ALTA");
        when(repository.save(evento)).thenReturn(guardado);

        // Act
        EventoCrisis resultado = service.guardar(evento);

        // Assert
        assertEquals(1L, resultado.getId());
        verify(repository).save(evento);
    }

    @Test
    @DisplayName("Actualizar modifica los campos de un evento existente y lo guarda")
    void actualizar_idExistente_actualizaCamposYGuarda() {
        // Arrange
        EventoCrisis existente = crearEvento(1L, 30, "BAJA");
        EventoCrisis datos = crearEvento(null, 90, "ALTA");
        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(any(EventoCrisis.class))).thenAnswer(inv -> inv.getArgument(0));

        // Act
        Optional<EventoCrisis> resultado = service.actualizar(1L, datos);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals(90, resultado.get().getDuracion());
        assertEquals("ALTA", resultado.get().getGravedad());
        verify(repository).save(existente);
    }

    @Test
    @DisplayName("Actualizar devuelve vacío y no guarda si el evento no existe")
    void actualizar_idInexistente_devuelveVacioYNoGuarda() {
        // Arrange
        EventoCrisis datos = crearEvento(null, 90, "ALTA");
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<EventoCrisis> resultado = service.actualizar(99L, datos);

        // Assert
        assertTrue(resultado.isEmpty());
        verify(repository, never()).save(any(EventoCrisis.class));
    }

    @Test
    @DisplayName("Eliminar borra el evento y devuelve true si existe")
    void eliminar_idExistente_devuelveTrueYBorra() {
        // Arrange
        when(repository.existsById(1L)).thenReturn(true);

        // Act
        boolean resultado = service.eliminar(1L);

        // Assert
        assertTrue(resultado);
        verify(repository).deleteById(1L);
    }

    @Test
    @DisplayName("Eliminar devuelve false y no borra nada si el evento no existe")
    void eliminar_idInexistente_devuelveFalseYNoBorra() {
        // Arrange
        when(repository.existsById(99L)).thenReturn(false);

        // Act
        boolean resultado = service.eliminar(99L);

        // Assert
        assertFalse(resultado);
        verify(repository, never()).deleteById(99L);
    }
}