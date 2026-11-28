package tn.esprit.autoloc.autoloc.api.web.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import jakarta.validation.ConstraintViolationException;
import java.util.List;

@RestControllerAdvice
public class ApiExceptionHandler {
    public record Erreur(String message, List<String> details) {}

    @ExceptionHandler(org.springframework.web.server.ResponseStatusException.class)
    public ResponseEntity<Erreur> statut(org.springframework.web.server.ResponseStatusException ex) {
        return ResponseEntity.status(ex.getStatusCode()).body(new Erreur(
                ex.getReason() == null ? "Operation impossible" : ex.getReason(), List.of()));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Erreur> contrainte(DataIntegrityViolationException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new Erreur(
                "Operation impossible : valeur unique deja utilisee ou association existante", List.of()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Erreur> validation(MethodArgumentNotValidException ex) {
        return ResponseEntity.badRequest().body(new Erreur("Donnees invalides",
                ex.getBindingResult().getAllErrors().stream().map(e -> e.getDefaultMessage()).toList()));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Erreur> validationService(ConstraintViolationException ex) {
        return ResponseEntity.badRequest().body(new Erreur("Donnees invalides",
                ex.getConstraintViolations().stream().map(v -> v.getMessage()).toList()));
    }
}
