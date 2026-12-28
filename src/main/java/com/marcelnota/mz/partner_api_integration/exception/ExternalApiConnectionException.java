package com.marcelnota.mz.partner_api_integration.exception;

/**
 * Representa uma falha de comunicação com uma API externa,
 * preservando a causa técnica original do problema.
 */
public class ExternalApiConnectionException extends RuntimeException {

    public ExternalApiConnectionException(
            String message,
            Throwable cause) {

        // Preserva a mensagem e a excepção original.
        super(message, cause);
    }
}