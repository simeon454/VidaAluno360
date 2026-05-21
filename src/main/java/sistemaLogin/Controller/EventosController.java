package sistemaLogin.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.EventosEntity;
import sistemaLogin.Service.EventosService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/conquistas")
@RequiredArgsConstructor
@CrossOrigin("*")
public class EventosController {

    private EventosService service;

    @PostMapping
    public EventosEntity cadastrar(@RequestBody EventosEntity eventos) {

        return service.cadastrar(eventos);
    }

    @GetMapping
    public List<EventosEntity> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public EventosEntity buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public EventosEntity atualizar(
            @PathVariable Long id,
            @RequestBody EventosEntity eventos) {

        return service.atualizar(id, eventos);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {

        service.deletar(id);

        return "Evento deletado com sucesso";
    }
}