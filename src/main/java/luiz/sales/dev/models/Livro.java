package luiz.sales.dev.models;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "livros")
public class Livro implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Getter
	@Column(unique = true)
	private String isbn;
	
	@Getter
	private String titulo;
	
	@Getter
	private String autor;
	
	@Getter
	@Column(name = "ano_publicacao")
	private LocalDate anoPublicacao;
	
	@Getter
	@Setter
	private boolean status;
}
