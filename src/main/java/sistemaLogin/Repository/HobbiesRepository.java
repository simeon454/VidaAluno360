package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.HobbiesEntity;

public interface HobbiesRepository extends JpaRepository<HobbiesEntity, Long> {

}