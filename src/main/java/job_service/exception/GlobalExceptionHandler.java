package job_service.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Ressource introuvable → 404
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(RuntimeException e) {
        Map<String, Object> error = new HashMap<>();
        error.put("status", "error");
        error.put("code", 404);
        error.put("message", e.getMessage());
        error.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(404).body(error);
    }

    // Erreur générale → 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneral(Exception e) {
        Map<String, Object> error = new HashMap<>();
        error.put("status", "error");
        error.put("code", 500);
        error.put("message", "Erreur serveur : " + e.getMessage());
        error.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(500).body(error);
    }
}