package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.AlunoEntity;

public interface AlunoRepository extends JpaRepository<AlunoEntity, Long> {

}