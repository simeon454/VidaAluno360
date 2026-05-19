package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.ConquistasEntity;
import sistemaLogin.Repository.ConquistasRepository;

@Service
@RequiredArgsConstructor
public class ConquistasService {

    private ConquistasRepository repository;

    public ConquistasEntity cadastrar(ConquistasEntity conquistas) {
        return repository.save(conquistas);
    }

    public List<ConquistasEntity> listar() {
        return repository.findAll();
    }

    public ConquistasEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conquista não encontrado"));
    }

    public ConquistasEntity atualizar(Long id, ConquistasEntity conquistas) {

    	ConquistasEntity conquistasExistente = buscarPorId(id);

        conquistasExistente.setNome(conquistas.getNome());
        conquistasExistente.setIdade(conquistas.getIdade());
        conquistasExistente.setEmail(conquistas.getEmail());
        conquistasExistente.setTelefone(conquistas.getTelefone());
        conquistasExistente.setTurma(conquistas.getTurma());
        conquistasExistente.setStatus(conquistas.getStatus());

        return repository.save(conquistasExistente);
    }

    public void deletar(Long id) {

    	ConquistasEntity conquistas = buscarPorId(id);

        repository.delete(conquistas);
    }
}