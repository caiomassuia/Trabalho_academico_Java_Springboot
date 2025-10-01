package meu.projeto.catalogo.livros.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String handleException(Exception ex, Model model) {
        model.addAttribute("erroMensagem", "Ocorreu um erro inesperado. Contate o suporte.");
        model.addAttribute("erroDetalhes", ex.getMessage()); // Pode ocultar em produção
        return "erro"; // página erro.html
    }
}
