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
     * Trata erros 4xx representados pela excepção
     * personalizada da nossa aplicação.
     *
     * @param exception excepção lançada pelo PostService.
     * @param request pedido HTTP original recebido pela nossa API.
     * @return resposta com o código HTTP original e os detalhes do erro.
     */
    @ExceptionHandler(ExternalApiClientException.class)
    public ResponseEntity<ErrorResponse> handleClientError(
            ExternalApiClientException exception,
            HttpServletRequest request) {

        // Recupera o código HTTP original recebido da API externa.
        int statusCode = exception.getStatusCode();

        // Converte o código num objecto que representa um estado HTTP.
        HttpStatusCode status = HttpStatusCode.valueOf(statusCode);

        // Obtém a descrição correspondente ao estado HTTP.
        HttpStatus resolvedStatus = HttpStatus.resolve(statusCode);

        String error = resolvedStatus != null
                ? resolvedStatus.getReasonPhrase()
                : "Client Error";

        return buildErrorResponse(
                status,
                error,
                exception.getMessage(),
                request
        );
    }

    /**
     * Trata erros 5xx representados pela excepção
     * personalizada da nossa aplicação.
     *
     * @param exception excepção lançada pelo PostService.
     * @param request pedido HTTP original recebido pela nossa API.
     * @return resposta HTTP 502 para falhas do servidor externo.
     */
    @ExceptionHandler(ExternalApiServerException.class)
    public ResponseEntity<ErrorResponse> handleServerError(
            ExternalApiServerException exception,
            HttpServletRequest request) {

        // Regista o código HTTP original e os detalhes técnicos do erro.
        log.error(
                "A API externa devolveu HTTP {} ao processar o pedido {} {}",
                exception.getStatusCode(),
                request.getMethod(),
                request.getRequestURI(),
                exception
        );

        return buildErrorResponse(
                HttpStatus.BAD_GATEWAY,
                HttpStatus.BAD_GATEWAY.getReasonPhrase(),
                exception.getMessage(),
                request
        );
    }


    /**
     * Trata falhas de comunicação representadas pela
     * excepção personalizada da nossa aplicação.
     *
     * @param exception excepção lançada pelo PostService.
     * @param request pedido HTTP original recebido pela nossa API.
     * @return resposta HTTP 502 para falhas de comunicação.
     */
    @ExceptionHandler(ExternalApiConnectionException.class)
    public ResponseEntity<ErrorResponse> handleConnectionError(
            ExternalApiConnectionException exception,
            HttpServletRequest request) {

        // Regista a falha de comunicação e a sua causa técnica original.
        log.error(
                "Falha de comunicação com a API externa ao processar o pedido {} {}",
                request.getMethod(),
                request.getRequestURI(),
                exception
        );

        return buildErrorResponse(
                HttpStatus.BAD_GATEWAY,
                HttpStatus.BAD_GATEWAY.getReasonPhrase(),
                exception.getMessage(),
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