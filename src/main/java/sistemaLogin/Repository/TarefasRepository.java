package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.TarefasEntity;

public interface TarefasRepository extends JpaRepository<TarefasEntity, Long> {

}