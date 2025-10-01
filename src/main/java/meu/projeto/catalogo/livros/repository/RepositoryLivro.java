package meu.projeto.catalogo.livros.repository;

import meu.projeto.catalogo.livros.model.ModelLivro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepositoryLivro extends JpaRepository<ModelLivro, Long> {

    List<ModelLivro> findByTituloContainingIgnoreCase(String titulo);

    List<ModelLivro> findByAutorContainingIgnoreCase(String autor);

    List<ModelLivro> findByGeneroContainingIgnoreCase(String genero);
}
