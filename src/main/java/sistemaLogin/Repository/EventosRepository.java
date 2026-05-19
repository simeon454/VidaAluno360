package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.EventosEntity;

public interface EventosRepository extends JpaRepository<EventosEntity, Long> {

}