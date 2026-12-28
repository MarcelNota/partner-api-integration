package com.marcelnota.mz.partner_api_integration.exception;

/**
 * Representa uma situação em que a publicação solicitada
 * não foi encontrada.
 * extends RuntimeException Porque queremos criar uma excepção própria
 * que possa ser lançada durante a execução da aplicação, sem obrigar os métodos
 * a declarar throws ou a utilizar blocos try-catch.
 */
public class PostNotFoundException extends RuntimeException {

    public PostNotFoundException(String message) {

        // super(message) Envia a mensagem recebida para o construtor da classe-pai RuntimeException.
        super(message);
    }
}