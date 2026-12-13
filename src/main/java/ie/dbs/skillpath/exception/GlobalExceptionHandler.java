
package ie.dbs.skillpath.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.util.Map;

// Handles exceptions globally across the application.
// This avoids writing the same exception-handling logic in every controller.
@ControllerAdvice
public class GlobalExceptionHandler {

    // Handles ResourceNotFoundException whenever it occurs
    // in a controller request handled by Spring.
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleResourceNotFound(
            ResourceNotFoundException exception) {

        // Creates a structured error response containing:
        // "error"   - a short description of the error.
        // "message" - the detailed message from the exception.
        Map<String, String> error = Map.of(
                "error", "Resource Not Found",
                "message", exception.getMessage()
        );

        // Returns HTTP 404 (NOT_FOUND) along with the error response body.
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(error);
    }
}
