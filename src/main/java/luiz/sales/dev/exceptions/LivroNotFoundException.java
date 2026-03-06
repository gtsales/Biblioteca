package luiz.sales.dev.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class LivroNotFoundException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	private String message;
}
