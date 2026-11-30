package Q.Seizure.Wear.service;

import Q.Seizure.Wear.model.EventoCrisis;
import Q.Seizure.Wear.repository.EventoCrisisRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventoCrisisService {

    private final EventoCrisisRepository repository;

    public EventoCrisisService(EventoCrisisRepository repository) {
        this.repository = repository;
    }

    public List<EventoCrisis> listar() {
        return repository.findAll();
    }

    public Optional<EventoCrisis> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public EventoCrisis guardar(EventoCrisis evento) {
        return repository.save(evento);
    }

    public Optional<EventoCrisis> actualizar(Long id, EventoCrisis datos) {
        return repository.findById(id).map(evento -> {
            evento.setFechaHora(datos.getFechaHora());
            evento.setDuracion(datos.getDuracion());
            evento.setGravedad(datos.getGravedad());
            return repository.save(evento);
        });
    }

    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}