package luiz.sales.dev.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import luiz.sales.dev.models.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long>{

	List<Livro> findAllByStatus(boolean status);
	Optional<Livro> findByIsbn(String isbn);
}
