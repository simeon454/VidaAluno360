package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.MetasEntity;
import sistemaLogin.Repository.MetasRepository;

@Service
@RequiredArgsConstructor
public class MetasService {

    private MetasRepository repository;

    public MetasEntity cadastrar(MetasEntity metas) {
        return repository.save(metas);
    }

    public List<MetasEntity> listar() {
        return repository.findAll();
    }

    public MetasEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    public MetasEntity atualizar(Long id, MetasEntity metas) {

    	MetasEntity metasExistente = buscarPorId(id);

        metasExistente.setNome(metas.getNome());
        metasExistente.setIdade(metas.getIdade());
        metasExistente.setEmail(metas.getEmail());
        metasExistente.setTelefone(metas.getTelefone());
        metasExistente.setTurma(metas.getTurma());
        metasExistente.setStatus(metas.getStatus());

        return repository.save(metasExistente);
    }

    public void deletar(Long id) {

    	MetasEntity metas = buscarPorId(id);

        repository.delete(metas);
    }
}