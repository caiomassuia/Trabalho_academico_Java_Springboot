package meu.projeto.catalogo.livros.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name="livro_info")
public class ModelLivro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título é obrigatório.")
    @Size(max = 150, message = "O título deve ter no máximo 150 caracteres.")
    private String titulo;

    @NotBlank(message = "O autor/diretor é obrigatório.")
    @Size(max = 100, message = "O nome do autor deve ter no máximo 100 caracteres.")
    private String autor;

    @NotNull(message = "O ano de lançamento é obrigatório.")
    @Min(value = 1000, message = "Ano inválido. Use um ano maior que 1000.")
    @Max(value = 2100, message = "Ano inválido. Use um ano menor que 2100.")
    private Integer anoLancamento;

    @NotBlank(message = "O gênero é obrigatório.")
    private String genero;

    @Size(max = 1000, message = "A sinopse deve ter no máximo 1000 caracteres.")
    private String sinopse;

    public ModelLivro(){
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }
}
