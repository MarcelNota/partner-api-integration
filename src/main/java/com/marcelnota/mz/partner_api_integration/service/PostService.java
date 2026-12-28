package com.marcelnota.mz.partner_api_integration.service;

import com.marcelnota.mz.partner_api_integration.client.JsonPlaceholderClient;
import com.marcelnota.mz.partner_api_integration.dto.external.PostResponse;
import com.marcelnota.mz.partner_api_integration.exception.ExternalApiClientException;
import com.marcelnota.mz.partner_api_integration.exception.PostNotFoundException;

import org.springframework.stereotype.Service;

/**
 * Serviço responsável pela lógica da aplicação
 * relacionada com a consulta de publicações.
 */
@Service
public class PostService {

    // Componente responsável pela comunicação com a API externa.
    private final JsonPlaceholderClient jsonPlaceholderClient;

    /**
     * Injecção de dependência através do construtor.
     */
    public PostService(JsonPlaceholderClient jsonPlaceholderClient) {
        this.jsonPlaceholderClient = jsonPlaceholderClient;
    }

    /**
     * Consulta uma publicação através do seu identificador.
     *
     * @param postId identificador da publicação.
     * @return publicação encontrada.
     */
    public PostResponse findPostById(Long postId) {

        try {

            // Delega a comunicação externa ao cliente especializado.
            return jsonPlaceholderClient.findPostById(postId);

        } catch (ExternalApiClientException exception) {

            // Interpreta HTTP 404 como uma publicação inexistente.
            if (exception.getStatusCode() == 404) {

                throw new PostNotFoundException(
                        "A publicação solicitada não foi encontrada na API externa."
                );
            }

            // Mantém os restantes erros 4xx para o tratamento global.
            throw exception;
        }
    }
}