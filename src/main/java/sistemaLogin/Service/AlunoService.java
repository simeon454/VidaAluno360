package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.AlunoEntity;
import sistemaLogin.Repository.AlunoRepository;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private AlunoRepository repository;

    public AlunoEntity cadastrar(AlunoEntity aluno) {
        return repository.save(aluno);
    }

    public List<AlunoEntity> listar() {
        return repository.findAll();
    }

    public AlunoEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    public AlunoEntity atualizar(Long id, AlunoEntity aluno) {

        AlunoEntity alunoExistente = buscarPorId(id);

        alunoExistente.setNome(aluno.getNome());
        alunoExistente.setIdade(aluno.getIdade());
        alunoExistente.setEmail(aluno.getEmail());
        alunoExistente.setTelefone(aluno.getTelefone());
        alunoExistente.setTurma(aluno.getTurma());
        alunoExistente.setStatus(aluno.getStatus());

        return repository.save(alunoExistente);
    }

    public void deletar(Long id) {

        AlunoEntity aluno = buscarPorId(id);

        repository.delete(aluno);
    }
}