package com.example.ol;

import com.example.ol.Exceptions.*;
import org.springframework.beans.factory.parsing.Problem;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionsHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ProblemDetail NotFound(UserNotFoundException ex){
        ProblemDetail p = ProblemDetail.forStatus(404);
        p.setTitle("UserId inexistente");
        p.setDetail(ex.getMessage());
        return p;
    }

    @ExceptionHandler(UserAlreadyExistsExceptions.class)
    public ProblemDetail Conflict(UserAlreadyExistsExceptions ex){
        ProblemDetail p = ProblemDetail.forStatus(409);
        p.setTitle("Username o email ya registrado");
        p.setDetail(ex.getMessage());
        return p;
    }


    @ExceptionHandler(EventNotFoundException.class)
    public ProblemDetail NotFound(EventNotFoundException ex){
        ProblemDetail p = ProblemDetail.forStatus(404);
        p.setTitle("Inscripcion o consulta con eventId inexistente");
        p.setDetail(ex.getMessage());
        return p;
    }

    @ExceptionHandler(EventNotOpenException.class)
    public ProblemDetail BadRequest(EventNotOpenException ex){
        ProblemDetail p = ProblemDetail.forStatus(400);
        p.setTitle("Status del evento no es igual a OPEN ");
        p.setDetail(ex.getMessage());
        return p;
    }

    @ExceptionHandler(EventFullException.class)
    public ProblemDetail Conflict(EventFullException ex){
        ProblemDetail p = ProblemDetail.forStatus(409);
        p.setTitle("available spots = 0 ");
        p.setDetail(ex.getMessage());
        return p;
    }


    @ExceptionHandler(AlreadyRegisteredException.class)
    public ProblemDetail Conflict(AlreadyRegisteredException ex){
        ProblemDetail p = ProblemDetail.forStatus(409);
        p.setTitle("El usuario esta queriendo inscribirse por segunda vez");
        p.setDetail(ex.getMessage());
        return p;
    }

}
