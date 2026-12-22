package com.marcelnota.mz.partner_api_integration.service;

import com.marcelnota.mz.partner_api_integration.dto.external.PostResponse;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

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

        return restClient
                .get()                         // Define o método HTTP GET.
                .uri("/posts/{id}", postId)    // Define o recurso e o ID.
                .retrieve()                    // Executa o pedido e obtém a resposta.
                .body(PostResponse.class);    // Converte JSON em objecto Java.
    }
}