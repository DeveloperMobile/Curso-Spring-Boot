package com.developermobile.demoparkapi.exception;

import lombok.Getter;

@Getter
public class ReciboCheckInNotFoundException extends RuntimeException {
    private String recurso;
    private String codigo;

    public ReciboCheckInNotFoundException(String message) {
        super(message);
    }

    public ReciboCheckInNotFoundException(String recurso, String codigo) {
        this.recurso = recurso;
        this.codigo = codigo;
    }
}
