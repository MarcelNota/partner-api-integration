package com.marcelnota.mz.partner_api_integration.exception;

/**
 * Representa erros HTTP 5xx recebidos de uma API externa,
 * preservando o código de estado original.
 */
public class ExternalApiServerException extends RuntimeException {

    // Guarda o código HTTP original recebido da API externa.
    private final int statusCode;

    public ExternalApiServerException(
            int statusCode,
            String message,
            Throwable cause) {

        // Preserva a mensagem e a causa técnica original.
        super(message, cause);

        this.statusCode = statusCode;
    }

    // Permite consultar o código HTTP original.
    public int getStatusCode() {
        return statusCode;
    }
}