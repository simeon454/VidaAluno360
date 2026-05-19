package sistemaLogin.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.CursosEntity;
import sistemaLogin.Service.CursosService;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CursosController {

    private CursosService service;

    @PostMapping
    public CursosEntity cadastrar(@RequestBody CursosEntity cursos) {

        return service.cadastrar(cursos);
    }

    @GetMapping
    public List<CursosEntity> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public CursosEntity buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public CursosEntity atualizar(
            @PathVariable Long id,
            @RequestBody CursosEntity cursos) {

        return service.atualizar(id, cursos);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {

        service.deletar(id);

        return "Aluno deletado com sucesso";
    }
}