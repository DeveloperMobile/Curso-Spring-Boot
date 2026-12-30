package com.developermobile.demoparkapi.exception;

import lombok.Getter;

@Getter
public class CpfUniqueViolationException extends RuntimeException {
    private String recurso;
    private String codigo;

    public CpfUniqueViolationException(String message) {
        super(message);
    }

    public CpfUniqueViolationException(String recurso, String codigo) {
        this.recurso = recurso;
        this.codigo = codigo;
    }
}
