package be.pxl.festival.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

public class ActNotFoundException extends RuntimeException{
    public ActNotFoundException(Long id) {
        super("Act met id " + id + " bestaat niet");
    }

    @RestControllerAdvice
    public class GlobalExceptionHandler {

        @ExceptionHandler(ActNotFoundException.class)
        public ResponseEntity<Map<String, String>> handleNotFound(ActNotFoundException ex) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", ex.getMessage()));
        }
    }

}
