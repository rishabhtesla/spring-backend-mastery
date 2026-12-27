package com.rishabh.springmastery.web;

import com.rishabh.springmastery.application.TaskNotFoundException;
import com.rishabh.springmastery.application.TooManyOpenTasksException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Centralizes stable HTTP error translation instead of duplicating try/catch in controllers. */
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(TaskNotFoundException.class)
    ProblemDetail notFound(TaskNotFoundException exception) {
        return problem(HttpStatus.NOT_FOUND, "Task not found", exception.getMessage());
    }

    @ExceptionHandler(TooManyOpenTasksException.class)
    ProblemDetail capacity(TooManyOpenTasksException exception) {
        return problem(HttpStatus.CONFLICT, "Open task capacity reached", exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ProblemDetail invalidRequest(MethodArgumentNotValidException exception) {
        String detail = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .sorted()
                .findFirst()
                .orElse("request validation failed");
        return problem(HttpStatus.BAD_REQUEST, "Invalid request", detail);
    }

    private static ProblemDetail problem(HttpStatus status, String title, String detail) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setTitle(title);
        return problem;
    }
}
