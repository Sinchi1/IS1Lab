package org.truskovski.is1lab.exceptions;

import lombok.Getter;

import java.util.List;

@Getter
public class ValidationException extends RuntimeException {
    private final List<String> errors;

    public ValidationException(List<String> errors) {
        super(errors.toString());
        this.errors = errors;
    }
}
