package com.marcelnota.mz.partner_api_integration.exception;

import com.marcelnota.mz.partner_api_integration.dto.error.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.time.Instant;

/**
 * Responsável pelo tratamento global de excepções
 * ocorridas durante o processamento dos pedidos REST.
 *
 * Centraliza as respostas de erro da aplicação,
 * garantindo um formato consistente para os consumidores da API.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Regista os erros internos para permitir a sua investigação.
    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);


    /**
     * Trata a excepção personalizada quando uma publicação não é encontrada.
     *
     * @param exception excepção lançada pelo PostService.
     * @param request pedido HTTP original recebido pela nossa API.
     * @return resposta HTTP 404 com uma mensagem específica.
     */
    @ExceptionHandler(PostNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            PostNotFoundException exception,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.NOT_FOUND,
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                exception.getMessage(),
                request
        );
    }


    /**
     * Trata erros HTTP 4xx recebidos da API externa.
     *
     * @param exception excepção lançada pelo RestClient.
     * @param request pedido HTTP original recebido pela nossa API.
     * @return resposta com o estado HTTP recebido e os detalhes do erro.
     */


    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<ErrorResponse> handleClientError(
            HttpClientErrorException exception,
            HttpServletRequest request) {

        // Obtém a descrição correspondente ao código HTTP recebido.
        HttpStatus status = HttpStatus.resolve(
                exception.getStatusCode().value()
        );

        String error = status != null
                ? status.getReasonPhrase()
                : "Client Error";



        return buildErrorResponse(
                exception.getStatusCode(),
                error,
                "A API externa rejeitou o pedido.",
                request
        );
    }

    /**
     * Trata erros HTTP 5xx recebidos da API externa.
     *
     * A nossa aplicação devolve 502 Bad Gateway,
     * indicando uma falha no serviço externo.
     *
     * @param exception excepção lançada pelo RestClient.
     * @param request pedido HTTP original recebido pela nossa API.
     * @return resposta HTTP 502 com os detalhes do erro.
     */
    @ExceptionHandler(HttpServerErrorException.class)
    public ResponseEntity<ErrorResponse> handleServerError(
            HttpServerErrorException exception,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.BAD_GATEWAY,
                HttpStatus.BAD_GATEWAY.getReasonPhrase(),
                "A API externa encontrou um problema ao processar o pedido.",
                request
        );
    }

    /**
     * Trata falhas de comunicação com a API externa,
     * como problemas de ligação ou indisponibilidade.
     *
     * @param exception excepção lançada pelo RestClient.
     * @param request pedido HTTP original recebido pela nossa API.
     * @return resposta HTTP 502 com os detalhes do erro.
     */
    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<ErrorResponse> handleConnectionError(
            ResourceAccessException exception,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.BAD_GATEWAY,
                HttpStatus.BAD_GATEWAY.getReasonPhrase(),
                "Não foi possível estabelecer comunicação com a API externa.",
                request
        );
    }

    // NOVO MÉTODO: tratamento de erros internos (HTTP 500).
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpectedError(
            Exception exception,
            HttpServletRequest request) {

        log.error(
                "Erro inesperado ao processar o pedido {} {}",
                request.getMethod(),
                request.getRequestURI(),
                exception
        );

        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                "Ocorreu um erro interno ao processar o pedido.",
                request
        );
    }

    /**
     * Método auxiliar que constrói uma resposta de erro padronizada.
     *
     * Centraliza a criação do ErrorResponse para evitar
     * repetição de código nos diferentes métodos de tratamento.
     *
     * @param status código de estado HTTP.
     * @param error descrição do estado HTTP.
     * @param message mensagem explicativa do problema.
     * @param request pedido HTTP original.
     * @return resposta HTTP contendo o ErrorResponse.
     */
    private ResponseEntity<ErrorResponse> buildErrorResponse(
            HttpStatusCode status,
            String error,
            String message,
            HttpServletRequest request) {

        // Recolhe os dados do erro num único objecto DTO.
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                status.value(),
                error,
                message,
                request.getRequestURI()
        );

        // Devolve o DTO com o respectivo código de estado HTTP.
        return ResponseEntity
                .status(status)
                .body(errorResponse);
    }
}