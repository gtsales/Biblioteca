package luiz.sales.dev.interfaces;

import java.util.List;

import luiz.sales.dev.dtos.LivroRequestDto;
import luiz.sales.dev.dtos.LivroResponseDto;

public interface LivroService {

	void cadastrarLivro(LivroRequestDto livroDto);
	List<LivroResponseDto> visualizarLivros();
	LivroResponseDto encontrarLivroPorIsbn(String isbn);
	void deletarLivroPorIsbn(String isbn);
}
