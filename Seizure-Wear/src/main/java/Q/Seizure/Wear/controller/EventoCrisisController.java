package Q.Seizure.Wear.controller;

import Q.Seizure.Wear.model.EventoCrisis;
import Q.Seizure.Wear.service.EventoCrisisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoCrisisController {

    private final EventoCrisisService service;

    public EventoCrisisController(EventoCrisisService service) {
        this.service = service;
    }

    @GetMapping
    public List<EventoCrisis> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoCrisis> obtener(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public EventoCrisis crear(@RequestBody EventoCrisis evento) {
        return service.guardar(evento);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoCrisis> actualizar(@PathVariable Long id,
                                                   @RequestBody EventoCrisis datos) {
        return service.actualizar(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
