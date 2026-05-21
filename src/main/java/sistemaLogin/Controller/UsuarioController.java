package sistemaLogin.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.UsuarioEntity;
import sistemaLogin.Service.UsuarioService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UsuarioController {

    private UsuarioService service;

    @PostMapping
    public UsuarioEntity cadastrar(@RequestBody UsuarioEntity usuario) {

        return service.cadastrar(usuario);
    }

    @GetMapping
    public List<UsuarioEntity> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public UsuarioEntity buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public UsuarioEntity atualizar(
            @PathVariable Long id,
            @RequestBody UsuarioEntity usuario) {

        return service.atualizar(id, usuario);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {

        service.deletar(id);

        return "Tarefa deletada com sucesso";
    }
}