package sistemaLogin.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.HobbiesEntity;
import sistemaLogin.Service.HobbiesService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hobbies")
@RequiredArgsConstructor
@CrossOrigin("*")
public class HobbiesController {

    private HobbiesService service;

    @PostMapping
    public HobbiesEntity cadastrar(@RequestBody HobbiesEntity hobbies) {

        return service.cadastrar(hobbies);
    }

    @GetMapping
    public List<HobbiesEntity> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public HobbiesEntity buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public HobbiesEntity atualizar(
            @PathVariable Long id,
            @RequestBody HobbiesEntity hobbies) {

        return service.atualizar(id, hobbies);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {

        service.deletar(id);

        return "Hobbie deletado com sucesso";
    }
}