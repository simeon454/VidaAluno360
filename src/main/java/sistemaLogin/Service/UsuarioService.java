package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.UsuarioEntity;
import sistemaLogin.Repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private UsuarioRepository repository;

    public UsuarioEntity cadastrar(UsuarioEntity usuario) {
        return repository.save(usuario);
    }

    public List<UsuarioEntity> listar() {
        return repository.findAll();
    }

    public UsuarioEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrada"));
    }

    public UsuarioEntity atualizar(Long id, UsuarioEntity usuario) {

    	UsuarioEntity usuarioExistente = buscarPorId(id);

        usuarioExistente.setNome(usuario.getNome());
        usuarioExistente.setIdade(usuario.getIdade());
        usuarioExistente.setEmail(usuario.getEmail());
        usuarioExistente.setTelefone(usuario.getTelefone());
        usuarioExistente.setTurma(usuario.getTurma());
        usuarioExistente.setStatus(usuario.getStatus());

        return repository.save(usuarioExistente);
    }

    public void deletar(Long id) {

    	UsuarioEntity usuario = buscarPorId(id);

        repository.delete(usuario);
    }
}