package com.developermobile.demoparkapi.exception;

import lombok.Getter;

@Getter
public class VagaDisponivelExcepton extends RuntimeException {
    private String recurso;
    private String codigo;

    public VagaDisponivelExcepton(String message) {
        super(message);
    }

    public VagaDisponivelExcepton(String recurso, String codigo) {
        this.recurso = recurso;
        this.codigo = codigo;
    }
}
