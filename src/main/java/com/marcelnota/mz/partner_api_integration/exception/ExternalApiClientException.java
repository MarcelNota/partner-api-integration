package com.marcelnota.mz.partner_api_integration.exception;

/**
 * Representa erros HTTP 4xx recebidos de uma API externa,
 * preservando o código de estado HTTP original.
 */
public class ExternalApiClientException extends RuntimeException {

    // Guarda o código HTTP recebido da API externa.
    private final int statusCode;

    public ExternalApiClientException(
            int statusCode,
            String message,
            Throwable cause) {

        // Preserva a mensagem e a causa técnica original do erro.
        super(message, cause);

        this.statusCode = statusCode;
    }

    // Disponibiliza o código HTTP para o tratamento global.
    public int getStatusCode() {
        return statusCode;
    }
}