package luiz.sales.dev.dtos;

import java.io.Serializable;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@AllArgsConstructor
@Builder
public class LivroResponseDto implements Serializable{

	private static final long serialVersionUID = 1L;

	@Getter
	private String isbn;
	
	@Getter
	private String titulo;
	
	@Getter
	private String autor;
	
	@Getter
	private LocalDate anoPublicacao;
}
