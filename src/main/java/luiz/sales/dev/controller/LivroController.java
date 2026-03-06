package luiz.sales.dev.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import luiz.sales.dev.dtos.LivroRequestDto;
import luiz.sales.dev.dtos.LivroResponseDto;
import luiz.sales.dev.interfaces.LivroService;
import luiz.sales.dev.interfaces.api.LivroApi;

@RestController
@RequestMapping("/biblioteca")
@Slf4j
public class LivroController implements LivroApi{

	private final LivroService livroService;
	
	public LivroController(LivroService livroService) {
		this.livroService = livroService;
	}
	
	@Override
	@PostMapping("/cadastrar/livro")
	public ResponseEntity<Void> cadastrarLivro(LivroRequestDto livro) {
		
		log.debug("Iniciando o cadastro");
		
		livroService.cadastrarLivro(livro);
		
		log.debug("Cadastro finalizado");
		
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	@Override
	@GetMapping("/livros/todos")
	public ResponseEntity<List<LivroResponseDto>> visualizarLivros() {
		
		log.debug("Iniciando visualizar lista de livros");
		
		return ResponseEntity.status(HttpStatus.OK).body(livroService.visualizarLivros());
	}

	@Override
	@GetMapping("/livro/{isbn}")
	public ResponseEntity<LivroResponseDto> encontrarLivroPorIsbn(String isbn) {
		
		log.debug("Iniciando busca por livro");
		
		return ResponseEntity.status(HttpStatus.OK).body(livroService.encontrarLivroPorIsbn(isbn));
	}

	@Override
	@DeleteMapping("/livro/deletar/{isbn}")
	public ResponseEntity<Void> deletarLivroPorIsbn(String isbn) {
		
		log.debug("Iniciando deleção do livro");
		
		livroService.deletarLivroPorIsbn(isbn);
		
		return ResponseEntity.status(HttpStatus.OK).build();
	}
}
