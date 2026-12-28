package com.marcelnota.mz.partner_api_integration.service;

import com.marcelnota.mz.partner_api_integration.dto.external.PostResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.marcelnota.mz.partner_api_integration.exception.PostNotFoundException;
import org.springframework.web.client.HttpClientErrorException;

/**
 * Serviço responsável por comunicar com a API externa
 * JSONPlaceholder e consultar publicações.
 *
 * Utiliza o RestClient configurado em RestClientConfig
 * para enviar pedidos HTTP e receber respostas JSON.
 */
@Service
public class PostService {

    // Cliente HTTP configurado para comunicar com a API externa.
    private final RestClient restClient;

    /**
     * Injecção do RestClient através do construtor.
     *
     * O Spring disponibiliza o cliente previamente configurado
     * em RestClientConfig.
     */
    public PostService(RestClient restClient) {
        this.restClient = restClient;
    }

    /**
     * Consulta uma publicação através do seu identificador.
     *
     * Envia um pedido GET à API externa e converte
     * automaticamente a resposta JSON em PostResponse.
     *
     * @param postId identificador da publicação pretendida.
     * @return publicação recebida da API externa.
     */
    public PostResponse findPostById(Long postId) {

        try {
            return restClient
                    .get()
                    .uri("/posts/{id}", postId)
                    .retrieve()
                    .body(PostResponse.class);

        } catch (HttpClientErrorException.NotFound exception) {

            // Converte o erro técnico do Spring numa excepção da nossa aplicação.
            throw new PostNotFoundException(
                    "A publicação solicitada não foi encontrada na API externa."
            );
        }
    }

}