package sistemaLogin.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.AlunoEntity;
import sistemaLogin.Service.AlunoService;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AlunoController {

    private AlunoService service;

    @PostMapping
    public AlunoEntity cadastrar(@RequestBody AlunoEntity aluno) {

        return service.cadastrar(aluno);
    }

    @GetMapping
    public List<AlunoEntity> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public AlunoEntity buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public AlunoEntity atualizar(
            @PathVariable Long id,
            @RequestBody AlunoEntity aluno) {

        return service.atualizar(id, aluno);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {

        service.deletar(id);

        return "Aluno deletado com sucesso";
    }
}