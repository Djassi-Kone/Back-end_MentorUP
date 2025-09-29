package org.groupe11.lespetitsanges.Config;

import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.security.authentication.AccountStatusException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.nio.file.AccessDeniedException;
import java.security.SignatureException;

@ControllerAdvice
public class ExceptionResolver extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleSecurityException(Exception exception) {

        if (exception instanceof BadCredentialsException) {
            return createProblemDetail(HttpStatus.UNAUTHORIZED, exception.getMessage(), "L'email ou mot de passe est incorrect");
        } else if (exception instanceof AccountStatusException) {
            return createProblemDetail(HttpStatus.FORBIDDEN, exception.getMessage(), "Le compte est verrouillé");
        } else if (exception instanceof AccessDeniedException) {
            return createProblemDetail(HttpStatus.FORBIDDEN, exception.getMessage(), "Vous n'êtes pas autorisé à accéder à cette ressource");
        } else if (exception instanceof SignatureException) {
            return createProblemDetail(HttpStatus.FORBIDDEN, exception.getMessage(), "Token invalide");
        } else if (exception instanceof ExpiredJwtException) {
            return createProblemDetail(HttpStatus.FORBIDDEN, exception.getMessage(), "Votre token est expiré");
        } else {
            return createProblemDetail(HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage(), "Erreur interne inconnue du serveur.");
        }
    }

    private ProblemDetail createProblemDetail(HttpStatus status, String message, String description) {
        ProblemDetail detail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(status.value()), message);
        detail.setProperty("description", description);
        return detail;
    }
}
