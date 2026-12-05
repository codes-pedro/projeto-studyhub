package org.example.infra.exceptions;

public class BancoDeDadosException extends RuntimeException {
    public BancoDeDadosException(String message, Exception causa) {
        super(message, causa);
    }
}
