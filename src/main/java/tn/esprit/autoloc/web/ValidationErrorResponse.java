package tn.esprit.autoloc.web;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Réponse 400 renvoyée en cas d'échec de validation d'un DTO :
 * "errors" contient un message par champ invalide (nom du champ -> message).
 */
public record ValidationErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> errors
) {}
