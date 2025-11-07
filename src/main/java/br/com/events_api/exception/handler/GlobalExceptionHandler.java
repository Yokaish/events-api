package br.com.events_api.exception.handler;

import br.com.events_api.exception.ErrorMessageDTO;
import br.com.events_api.exception.EventNotFoundException;
import br.com.events_api.exception.SubscriptionConflicException;
import br.com.events_api.exception.UserIndicatorNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<ErrorMessageDTO> handleEventNotFound(EventNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorMessageDTO(ex.getMessage()));
    }

    @ExceptionHandler(SubscriptionConflicException.class)
    public ResponseEntity<ErrorMessageDTO> handleSubscriptionConflict(SubscriptionConflicException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorMessageDTO(ex.getMessage()));
    }

    @ExceptionHandler(UserIndicatorNotFoundException.class)
    public ResponseEntity<ErrorMessageDTO> handleUserIndicatorNotFound(UserIndicatorNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorMessageDTO(ex.getMessage()));
    }

//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorMessageDTO> handleGenericException(Exception ex) {
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                .body(new ErrorMessageDTO("Ocorreu um erro inesperado"));
//    }
}
