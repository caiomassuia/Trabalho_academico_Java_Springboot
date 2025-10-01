package meu.projeto.catalogo.livros.controller;

import meu.projeto.catalogo.livros.model.ModelLivro;
import meu.projeto.catalogo.livros.repository.RepositoryLivro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.*;

@Controller
@RequestMapping("/livros")
public class ControllerLivro {

    @Autowired
    private RepositoryLivro livroRepository;

    // ---------------------------
    // LISTAR / BUSCAR
    // ---------------------------
    @GetMapping
    public String listarLivros(
            Model model,
            @RequestParam(value = "q", required = false) String q,
            @RequestParam(value = "field", required = false, defaultValue = "all") String field) {

        List<ModelLivro> livros;
        String searchError = null;

        if (q == null || q.isBlank()) {
            livros = livroRepository.findAll();
        } else {
            switch (field) {
                case "id":
                    try {
                        Long id = Long.parseLong(q);
                        Optional<ModelLivro> opt = livroRepository.findById(id);
                        livros = opt.map(List::of).orElseGet(List::of);
                    } catch (NumberFormatException e) {
                        livros = List.of();
                        searchError = "ID inválido. Use apenas números.";
                    }
                    break;
                case "titulo":
                    livros = livroRepository.findByTituloContainingIgnoreCase(q);
                    break;
                case "autor":
                    livros = livroRepository.findByAutorContainingIgnoreCase(q);
                    break;
                case "genero":
                    livros = livroRepository.findByGeneroContainingIgnoreCase(q);
                    break;
                default: // all
                    Set<ModelLivro> conjunto = new LinkedHashSet<>();
                    conjunto.addAll(livroRepository.findByTituloContainingIgnoreCase(q));
                    conjunto.addAll(livroRepository.findByAutorContainingIgnoreCase(q));
                    conjunto.addAll(livroRepository.findByGeneroContainingIgnoreCase(q));
                    try {
                        Long id = Long.parseLong(q);
                        livroRepository.findById(id).ifPresent(conjunto::add);
                    } catch (NumberFormatException ignored) {}
                    livros = new ArrayList<>(conjunto);
                    break;
            }
        }

        model.addAttribute("listaDeLivros", livros);
        model.addAttribute("q", q);
        model.addAttribute("field", field);
        if (searchError != null) model.addAttribute("searchError", searchError);

        return "lista-livros";
    }

    // ---------------------------
    // FORMULÁRIO NOVO LIVRO
    // ---------------------------
    @GetMapping("/novo")
    public String novoLivroForm(Model model) {
        model.addAttribute("livro", new ModelLivro());
        return "form-livro";
    }

    // ---------------------------
    // SALVAR (CREATE)
    // ---------------------------
    @PostMapping("/salvar")
    public String salvarLivro(@Valid @ModelAttribute("livro") ModelLivro livro,
                              BindingResult result,
                              Model model) {
        if (result.hasErrors()) {
            return "form-livro"; // volta para o formulário mostrando erros
        }
        livroRepository.save(livro);
        return "redirect:/livros";
    }

    // ---------------------------
    // FORMULÁRIO EDITAR
    // ---------------------------
    @GetMapping("/editar/{id}")
    public String editarLivroForm(@PathVariable Long id, Model model) {
        Optional<ModelLivro> opt = livroRepository.findById(id);
        if (opt.isPresent()) {
            model.addAttribute("livro", opt.get());
            return "form-livro";
        } else {
            return "redirect:/livros";
        }
    }

    // ---------------------------
    // ATUALIZAR (UPDATE)
    // ---------------------------
    @PostMapping("/atualizar")
    public String atualizarLivro(@Valid @ModelAttribute("livro") ModelLivro livro,
                                 BindingResult result,
                                 Model model) {
        if (result.hasErrors()) {
            return "form-livro"; // volta para o formulário mostrando erros
        }
        livroRepository.save(livro);
        return "redirect:/livros";
    }

    // ---------------------------
    // EXCLUIR (DELETE)
    // ---------------------------
    @GetMapping("/excluir/{id}")
    public String excluirLivro(@PathVariable Long id) {
        livroRepository.deleteById(id);
        return "redirect:/livros";
    }
}
