package example.api.controller;

import example.api.common.exception.CustomerNotFoundException;
import example.api.common.exception.InvalidCustomerException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Turns customer errors into HTTP responses.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

    /**
     * Answers 404 when a customer does not exist.
     *
     * @param e the error
     * @return the error body
     */
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<Map<String, Object>> notFound(CustomerNotFoundException e) {
        return error(HttpStatus.NOT_FOUND, e.getMessage(), null);
    }

    /**
     * Answers 400 when customer data is invalid.
     *
     * @param e the error
     * @return the error body
     */
    @ExceptionHandler(InvalidCustomerException.class)
    public ResponseEntity<Map<String, Object>> invalid(InvalidCustomerException e) {
        return error(HttpStatus.BAD_REQUEST, e.getMessage(), e.getField());
    }

    private ResponseEntity<Map<String, Object>> error(HttpStatus status, String message, String field) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", status.value());
        body.put("message", message);
        if (field != null) {
            body.put("field", field);
        }
        return ResponseEntity.status(status).body(body);
    }
}
