package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.TarefasEntity;
import sistemaLogin.Repository.TarefasRepository;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private TarefasRepository repository;

    public TarefasEntity cadastrar(TarefasEntity tarefas) {
        return repository.save(tarefas);
    }

    public List<TarefasEntity> listar() {
        return repository.findAll();
    }

    public TarefasEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefas não encontrada"));
    }

    public TarefasEntity atualizar(Long id, TarefasEntity tarefas) {

    	TarefasEntity tarefasExistente = buscarPorId(id);

        tarefasExistente.setNome(tarefas.getNome());
        tarefasExistente.setIdade(tarefas.getIdade());
        tarefasExistente.setEmail(tarefas.getEmail());
        tarefasExistente.setTelefone(tarefas.getTelefone());
        tarefasExistente.setTurma(tarefas.getTurma());
        tarefasExistente.setStatus(tarefas.getStatus());

        return repository.save(tarefasExistente);
    }

    public void deletar(Long id) {

    	TarefasEntity tarefas = buscarPorId(id);

        repository.delete(tarefas);
    }
}