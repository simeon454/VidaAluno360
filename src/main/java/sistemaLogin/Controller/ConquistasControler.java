package sistemaLogin.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.ConquistasEntity;
import sistemaLogin.Service.ConquistasService;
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
public class ConquistasControler {

    private ConquistasService service;

    @PostMapping
    public ConquistasEntity cadastrar(@RequestBody ConquistasEntity conquistas) {

        return service.cadastrar(conquistas);
    }

    @GetMapping
    public List<ConquistasEntity> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public ConquistasEntity buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ConquistasEntity atualizar(
            @PathVariable Long id,
            @RequestBody ConquistasEntity conquistas) {

        return service.atualizar(id, conquistas);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {

        service.deletar(id);

        return "Aluno deletado com sucesso";
    }
}