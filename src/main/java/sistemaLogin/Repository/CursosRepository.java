package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.CursosEntity;

public interface CursosRepository extends JpaRepository<CursosEntity, Long> {

}