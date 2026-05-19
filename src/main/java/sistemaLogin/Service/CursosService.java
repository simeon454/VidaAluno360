package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.CursosEntity;
import sistemaLogin.Repository.CursosRepository;

@Service
@RequiredArgsConstructor
public class CursosService {

    private CursosRepository repository;

    public CursosEntity cadastrar(CursosEntity cursos) {
        return repository.save(cursos);
    }

    public List<CursosEntity> listar() {
        return repository.findAll();
    }

    public CursosEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cursos não encontrado"));
    }

    public CursosEntity atualizar(Long id, CursosEntity cursos) {

    	CursosEntity cursosExistente = buscarPorId(id);

        cursosExistente.setNome(cursos.getNome());
        cursosExistente.setIdade(cursos.getIdade());
        cursosExistente.setEmail(cursos.getEmail());
        cursosExistente.setTelefone(cursos.getTelefone());
        cursosExistente.setTurma(cursos.getTurma());
        cursosExistente.setStatus(cursos.getStatus());

        return repository.save(cursosExistente);
    }

    public void deletar(Long id) {

    	CursosEntity cursos = buscarPorId(id);

        repository.delete(cursos);
    }
}