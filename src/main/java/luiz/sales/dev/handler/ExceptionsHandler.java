package luiz.sales.dev.handler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import luiz.sales.dev.exceptions.LivroNotFoundException;

@RestControllerAdvice
public class ExceptionsHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {

	    Map<String, String> erros = new HashMap<>();

	    ex.getBindingResult().getFieldErrors().forEach(error -> {
	        erros.put(error.getField(), error.getDefaultMessage());
	    });

	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<String> handleDataIntegrity(DataIntegrityViolationException ex) {

	    return ResponseEntity
	            .status(HttpStatus.CONFLICT)
	            .body("Registro duplicado ou violação de integridade. " + ex.getMostSpecificCause());
	}
	
	@ExceptionHandler(LivroNotFoundException.class)
	public ResponseEntity<String> handleLivroNotFoundExceptionErrors(LivroNotFoundException ex) {

		String erro = ex.getMessage();

	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
	}
}
