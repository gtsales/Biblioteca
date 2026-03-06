package luiz.sales.dev.services;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.QueryTimeoutException;
import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import luiz.sales.dev.dtos.LivroRequestDto;
import luiz.sales.dev.dtos.LivroResponseDto;
import luiz.sales.dev.exceptions.LivroNotFoundException;
import luiz.sales.dev.interfaces.LivroService;
import luiz.sales.dev.models.Livro;
import luiz.sales.dev.repositories.LivroRepository;

@Service
@Slf4j
public class LivroServiceImpl implements LivroService{

	private final LivroRepository livroRepository;
	
	public LivroServiceImpl(LivroRepository livroRepository) {
		
		this.livroRepository = livroRepository;
	}
	
	@Override
	public void cadastrarLivro(LivroRequestDto livroDto) {
		
		log.debug("Iniciando o serviço de cadastrar livro!");
		
		Livro livro = convertDtoToModel(livroDto, true);
		
		try {
			
			livroRepository.save(livro);
		} catch (QueryTimeoutException e) {
			
			log.error("Erro ao tentar salvar livro no banco! {}", e.getMessage());
		}
		
		log.debug("Finalizando o serviço de cadastrar livro!");
	}
	
	@Override
	public List<LivroResponseDto> visualizarLivros() {
		
		log.debug("Iniciando a listagem de todos os livros!");
		
		return convertListOfModelToListOfDto(livroRepository.findAllByStatus(true));
	}
	
	@Override
	public LivroResponseDto encontrarLivroPorIsbn(String isbn) {
		
		log.debug("Iniciando a busca por livro!");
		
		Livro livro = livroRepository.findByIsbn(isbn).orElseThrow(()
				-> new LivroNotFoundException("Livro não encontrado para o ISBN: " + isbn));
		
		return convertModeloToDto(livro);
	}
	
	@Override
	@Transactional
	public void deletarLivroPorIsbn(String isbn) {
		
		Livro livro = livroRepository.findByIsbn(isbn).orElseThrow(()
				-> new LivroNotFoundException("Livro não encontrado para o ISBN: " + isbn));
		
		livro.setStatus(false);
		log.info("Livro com ISBN {} marcado como inativo", isbn);
	}
	
	private LivroResponseDto convertModeloToDto(Livro livro) {
		
		return LivroResponseDto.builder()
				.isbn(livro.getIsbn())
				.autor(livro.getAutor())
				.titulo(livro.getTitulo())
				.anoPublicacao(livro.getAnoPublicacao())
				.build();
	}
	
	private Livro convertDtoToModel(LivroRequestDto livroDto, boolean status) {
		
		return Livro.builder()
				.isbn(livroDto.getIsbn())
				.autor(livroDto.getAutor())
				.titulo(livroDto.getTitulo())
				.anoPublicacao(livroDto.getAnoPublicacao())
				.status(status)
				.build();
	}
	
	private List<LivroResponseDto> convertListOfModelToListOfDto(List<Livro> livros) {
		
		List<LivroResponseDto> livrosDto = new ArrayList<>();
		
		livros.stream().forEach(livro -> 
			
			livrosDto.add(
					LivroResponseDto.builder()
					.isbn(livro.getIsbn())
					.autor(livro.getAutor())
					.titulo(livro.getTitulo())
					.anoPublicacao(livro.getAnoPublicacao())
					.build())
		);
		
		return livrosDto;
	}
}