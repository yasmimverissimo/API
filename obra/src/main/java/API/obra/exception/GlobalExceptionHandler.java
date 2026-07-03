package API.obra.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErroResposta> handleResourceNotFound(
        ResourceNotFoundException ex,
        HttpServletRequest request) {

        ErroResposta erro = new ErroResposta(
                        LocalDateTime.now(),
                        HttpStatus.NOT_FOUND.value(),
                        "Recurso não encontrado",
                        ex.getMessage(),
                        request.getRequestURI()
        );
        return new ResponseEntity<>(erro, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErroResposta> handleBusinessException(
        BusinessException ex,
        HttpServletRequest request) {

                ErroResposta erro = new ErroResposta(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST.value(),
                         "Erro de negócio",
                        ex.getMessage(),
                        request.getRequestURI()
                );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> handleValidationException(
        MethodArgumentNotValidException ex,
        HttpServletRequest request) {
                List<String> detalhes = ex.getBindingResult().getFieldErrors().stream()
                        .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                        .toList();

                ErroResposta erro = new ErroResposta(
                        LocalDateTime.now(),
                 HttpStatus.BAD_REQUEST.value(),
                 "Erro de validação",
                 "Um ou mais campos estão inválidos",
                 request.getRequestURI(),
                 detalhes
                );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResposta> handleGenericException(
        Exception ex,
        HttpServletRequest request) {
                ErroResposta erro = new ErroResposta(
                        LocalDateTime.now(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        "Erro interno do servidor",
                        ex.getMessage(),
                        request.getRequestURI()
                );
        return new ResponseEntity<>(erro, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

