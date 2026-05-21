package sistemaLogin.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.TarefasEntity;
import sistemaLogin.Service.TarefasService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
@CrossOrigin("*")
public class TarefasController {

    private TarefasService service;

    @PostMapping
    public TarefasEntity cadastrar(@RequestBody TarefasEntity tarefas) {

        return service.cadastrar(tarefas);
    }

    @GetMapping
    public List<TarefasEntity> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public TarefasEntity buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public TarefasEntity atualizar(
            @PathVariable Long id,
            @RequestBody TarefasEntity tarefas) {

        return service.atualizar(id, tarefas);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {

        service.deletar(id);

        return "Tarefa deletada com sucesso";
    }
}