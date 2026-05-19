package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.HobbiesEntity;
import sistemaLogin.Repository.HobbiesRepository;

@Service
@RequiredArgsConstructor
public class HobbiesService {

    private HobbiesRepository repository;

    public HobbiesEntity cadastrar(HobbiesEntity hobbies) {
        return repository.save(hobbies);
    }

    public List<HobbiesEntity> listar() {
        return repository.findAll();
    }

    public HobbiesEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    public HobbiesEntity atualizar(Long id, HobbiesEntity hobbies) {

    	HobbiesEntity hobbiesExistente = buscarPorId(id);

        hobbiesExistente.setNome(hobbies.getNome());
        hobbiesExistente.setIdade(hobbies.getIdade());
        hobbiesExistente.setEmail(hobbies.getEmail());
        hobbiesExistente.setTelefone(hobbies.getTelefone());
        hobbiesExistente.setTurma(hobbies.getTurma());
        hobbiesExistente.setStatus(hobbies.getStatus());

        return repository.save(hobbiesExistente);
    }

    public void deletar(Long id) {

    	HobbiesEntity hobbies = buscarPorId(id);

        repository.delete(hobbies);
    }
}