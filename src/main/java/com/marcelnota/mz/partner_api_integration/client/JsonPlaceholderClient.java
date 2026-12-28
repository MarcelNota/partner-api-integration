package com.marcelnota.mz.partner_api_integration.client;

import com.marcelnota.mz.partner_api_integration.dto.external.PostResponse;
import com.marcelnota.mz.partner_api_integration.exception.ExternalApiClientException;
import com.marcelnota.mz.partner_api_integration.exception.ExternalApiConnectionException;
import com.marcelnota.mz.partner_api_integration.exception.ExternalApiServerException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

/**
 * Responsável pela comunicação HTTP com a API externa JSONPlaceholder.
 *
 * Centraliza os pedidos externos e converte as excepções
 * técnicas do RestClient em excepções da nossa aplicação.
 */
@Component
public class JsonPlaceholderClient {

    // Cliente HTTP configurado para comunicar com a API externa.
    private final RestClient restClient;

    /**
     * Injecção do RestClient através do construtor.
     *
     * O Spring disponibiliza o cliente configurado
     * na classe RestClientConfig.
     */
    public JsonPlaceholderClient(RestClient restClient) {
        this.restClient = restClient;
    }

    /**
     * Consulta uma publicação na API externa através do seu ID.
     *
     * @param postId identificador da publicação.
     * @return publicação recebida da API externa.
     */
    public PostResponse findPostById(Long postId) {

        try {
            return restClient
                    .get()
                    .uri("/posts/{id}", postId)
                    .retrieve()
                    .body(PostResponse.class);

        } catch (HttpClientErrorException exception) {

            // Converte erros HTTP 4xx numa excepção da nossa aplicação.
            throw new ExternalApiClientException(
                    exception.getStatusCode().value(),
                    "A API externa rejeitou o pedido.",
                    exception
            );

        } catch (HttpServerErrorException exception) {

            // Converte erros HTTP 5xx numa excepção da nossa aplicação.
            throw new ExternalApiServerException(
                    exception.getStatusCode().value(),
                    "A API externa encontrou um problema ao processar o pedido.",
                    exception
            );

        } catch (ResourceAccessException exception) {

            // Converte falhas de comunicação numa excepção da nossa aplicação.
            throw new ExternalApiConnectionException(
                    "Não foi possível estabelecer comunicação com a API externa.",
                    exception
            );
        }
    }
}