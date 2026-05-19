package sistemaLogin.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class ConquistasEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String nome;
	
	private Integer idade;
	
	private String email;
	
	private String telefone;
	
	private String turma;
	
	private String status;

	
}
   