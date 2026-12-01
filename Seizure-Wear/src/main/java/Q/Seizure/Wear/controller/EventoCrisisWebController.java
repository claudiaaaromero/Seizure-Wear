package Q.Seizure.Wear.controller;

import Q.Seizure.Wear.model.EventoCrisis;
import Q.Seizure.Wear.service.EventoCrisisService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/eventos")
public class EventoCrisisWebController {

    private final EventoCrisisService service;

    public EventoCrisisWebController(EventoCrisisService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("eventos", service.listar());
        return "eventos";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("evento", new EventoCrisis());
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute EventoCrisis evento) {
        service.guardar(evento);
        return "redirect:/eventos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        return service.buscarPorId(id).map(e -> {
            model.addAttribute("evento", e);
            return "formulario";
        }).orElse("redirect:/eventos");
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/eventos";
    }
}