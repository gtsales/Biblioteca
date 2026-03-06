package luiz.sales.dev.interfaces.api;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import luiz.sales.dev.dtos.LivroRequestDto;
import luiz.sales.dev.dtos.LivroResponseDto;

public interface LivroApi {

	ResponseEntity<Void> cadastrarLivro(@Valid @RequestBody LivroRequestDto livro);
	ResponseEntity<List<LivroResponseDto>> visualizarLivros();
	ResponseEntity<LivroResponseDto> encontrarLivroPorIsbn(@PathVariable String isbn);
	ResponseEntity<Void> deletarLivroPorIsbn(@PathVariable String isbn);
}
