package com.developermobile.demoparkapi.exception;

import lombok.Getter;

@Getter
public class UsernameUniqueViolationException extends RuntimeException {
    private String recurso;
    private String codigo;

    public UsernameUniqueViolationException(String message) {
        super(message);
    }

    public UsernameUniqueViolationException(String recurso, String codigo) {
        this.recurso = recurso;
        this.codigo = codigo;
    }
}
