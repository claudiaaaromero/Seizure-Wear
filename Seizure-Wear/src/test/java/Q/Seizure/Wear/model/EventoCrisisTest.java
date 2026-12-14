package Q.Seizure.Wear.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EventoCrisisTest {

    @Test
    @DisplayName("Un evento nuevo tiene todos sus campos sin rellenar")
    void constructor_sinArgumentos_camposPorDefecto() {
        // Arrange + Act
        EventoCrisis evento = new EventoCrisis();

        // Assert
        assertNull(evento.getId());
        assertNull(evento.getFechaHora());
        assertEquals(0, evento.getDuracion());
        assertNull(evento.getGravedad());
    }

    @Test
    @DisplayName("setId guarda el identificador y getId lo devuelve")
    void setId_conValor_getIdDevuelveElMismoValor() {
        // Arrange
        EventoCrisis evento = new EventoCrisis();

        // Act
        evento.setId(5L);

        // Assert
        assertEquals(5L, evento.getId());
    }

    @Test
    @DisplayName("setFechaHora guarda la fecha y getFechaHora la devuelve")
    void setFechaHora_conValor_getFechaHoraDevuelveElMismoValor() {
        // Arrange
        EventoCrisis evento = new EventoCrisis();
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 14, 3, 15);

        // Act
        evento.setFechaHora(fecha);

        // Assert
        assertEquals(fecha, evento.getFechaHora());
    }

    @Test
    @DisplayName("setDuracion guarda la duración y getDuracion la devuelve")
    void setDuracion_conValor_getDuracionDevuelveElMismoValor() {
        // Arrange
        EventoCrisis evento = new EventoCrisis();

        // Act
        evento.setDuracion(45);

        // Assert
        assertEquals(45, evento.getDuracion());
    }

    @Test
    @DisplayName("setGravedad guarda la gravedad y getGravedad la devuelve")
    void setGravedad_conValor_getGravedadDevuelveElMismoValor() {
        // Arrange
        EventoCrisis evento = new EventoCrisis();

        // Act
        evento.setGravedad("ALTA");

        // Assert
        assertEquals("ALTA", evento.getGravedad());
    }
}