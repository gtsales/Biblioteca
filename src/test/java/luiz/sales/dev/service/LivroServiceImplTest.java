package luiz.sales.dev.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import luiz.sales.dev.dtos.LivroRequestDto;
import luiz.sales.dev.dtos.LivroResponseDto;
import luiz.sales.dev.exceptions.LivroNotFoundException;
import luiz.sales.dev.models.Livro;
import luiz.sales.dev.repositories.LivroRepository;
import luiz.sales.dev.services.LivroServiceImpl;

@ExtendWith(MockitoExtension.class)
public class LivroServiceImplTest {

	@Mock
    private LivroRepository livroRepository;

    @InjectMocks
    private LivroServiceImpl livroService;
    
    @Captor
    private ArgumentCaptor<Livro> livroCaptor;
    
    @Test
    @DisplayName("Deve cadastrar um livro com sucesso e status ativo")
    void deveCadastrarLivroComSucesso() {
    	
        LivroRequestDto dto = LivroRequestDto.builder()
                .isbn("1234567890123")
                .titulo("Java Masterclass")
                .autor("Luiz Sales")
                .anoPublicacao(LocalDate.of(2023, 1, 1))
                .build();

        livroService.cadastrarLivro(dto);

        verify(livroRepository, times(1)).save(livroCaptor.capture());

        Livro livroSalvo = livroCaptor.getValue();

        assertThat(livroSalvo.getIsbn()).isEqualTo(dto.getIsbn());
        assertThat(livroSalvo.isStatus()).isTrue();
        assertThat(livroSalvo.getTitulo()).isEqualTo("Java Masterclass");
    }
    
    @Test
    @DisplayName("Deve encontar um livro buscando por isbn")
    void deveRetornarLivroBuscandoPorIsbnComSucesso() {
    	
    	String isbn = "12345";
		Livro livro = new Livro(null, isbn, "Java Masterclass", "Luiz", LocalDate.now(), true);
    	
        when(livroRepository.findByIsbn(isbn)).thenReturn(Optional.of(livro));

        LivroResponseDto livroResponseDto = livroService.encontrarLivroPorIsbn(isbn);
        
        verify(livroRepository, times(1)).findByIsbn(isbn);
        
        assertThat(livroResponseDto).isNotNull();
        assertThat(livroResponseDto.getIsbn()).isEqualTo(livro.getIsbn());
        assertThat(livroResponseDto.getAutor()).isEqualTo(livro.getAutor());
        assertThat(livroResponseDto.getTitulo()).isEqualTo(livro.getTitulo());
        
    }
    
    @Test
    @DisplayName("Livro não encontrado e disparo de erro LivroNotFoundException")
    void deveDisparaLivroNotFoundException() {
    	
    	String isbn = "12345";
    	
    	when(livroRepository.findByIsbn(isbn)).thenReturn(Optional.empty());

        assertThrows(LivroNotFoundException.class, () -> {
        	livroService.encontrarLivroPorIsbn(isbn);
        	});
        
        verify(livroRepository, times(1)).findByIsbn(isbn);
    }
    
    @Test
    @DisplayName("Deve fazer alteração de status para false")
    void deveAlterarStatusParaFalse() {
    	
    	String isbn = "12345";
		Livro livro = new Livro(null, isbn, "Java Masterclass", "Luiz", LocalDate.now(), true);

        when(livroRepository.findByIsbn(isbn)).thenReturn(Optional.of(livro));
        livroService.deletarLivroPorIsbn(isbn);
        
        assertThat(livro.isStatus()).isFalse();
        verify(livroRepository, times(1)).findByIsbn(isbn);
    }
}