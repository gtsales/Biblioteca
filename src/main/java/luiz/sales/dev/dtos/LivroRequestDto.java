package luiz.sales.dev.dtos;

import java.io.Serializable;
import java.time.LocalDate;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LivroRequestDto implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Getter
	@NotBlank(message = "Isbn não pode ser vazio ou nulo")
	@Size(min = 13, max = 13, message = "Isbn deve ter exatamente 13 caracteres")
	private String isbn;
	
	@Getter
	@NotBlank(message = " Titulo não pode ser vazio ou nulo")
	private String titulo;
	
	@Getter
	@NotBlank(message = "Autor não pode ser vazio ou nulo")
	private String autor;
	
	@Getter
	@NotNull(message = "Data de publicação não pode ser nulo")
	private LocalDate anoPublicacao;
}
