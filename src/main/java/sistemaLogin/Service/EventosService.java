package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.EventosEntity;
import sistemaLogin.Repository.EventosRepository;

@Service
@RequiredArgsConstructor
public class EventosService {

    private EventosRepository repository;

    public EventosEntity cadastrar(EventosEntity aluno) {
        return repository.save(aluno);
    }

    public List<EventosEntity> listar() {
        return repository.findAll();
    }

    public EventosEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
    }

    public EventosEntity atualizar(Long id, EventosEntity eventos) {

    	EventosEntity eventosExistente = buscarPorId(id);

        eventosExistente.setNome(eventos.getNome());
        eventosExistente.setIdade(eventos.getIdade());
        eventosExistente.setEmail(eventos.getEmail());
        eventosExistente.setTelefone(eventos.getTelefone());
        eventosExistente.setTurma(eventos.getTurma());
        eventosExistente.setStatus(eventos.getStatus());

        return repository.save(eventosExistente);
    }

    public void deletar(Long id) {

        EventosEntity eventos = buscarPorId(id);

        repository.delete(eventos);
    }
}