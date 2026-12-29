package com.marcelnota.mz.partner_api_integration.service;

import com.marcelnota.mz.partner_api_integration.client.JsonPlaceholderClient;
import com.marcelnota.mz.partner_api_integration.exception.ExternalApiClientException;
import com.marcelnota.mz.partner_api_integration.exception.PostNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.marcelnota.mz.partner_api_integration.exception.ExternalApiServerException;

import com.marcelnota.mz.partner_api_integration.exception.ExternalApiConnectionException;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private JsonPlaceholderClient jsonPlaceholderClient;

    @InjectMocks
    private PostService postService;

    @Test
    void findPostById_whenExternalApiReturns404_shouldThrowPostNotFoundException() {

        // Prepara uma excepção que representa a resposta HTTP 404.
        ExternalApiClientException externalException =
                new ExternalApiClientException(
                        404,
                        "A API externa rejeitou o pedido.",
                        null
                );

        // Configura o cliente simulado para lançar essa excepção.
        when(jsonPlaceholderClient.findPostById(9999L))
                .thenThrow(externalException);

        // Verifica se o serviço transforma a excepção recebida.
        assertThatThrownBy(() -> postService.findPostById(9999L))
                .isInstanceOf(PostNotFoundException.class)
                .hasMessage(
                        "A publicação solicitada não foi encontrada na API externa."
                );

        // Confirma que o serviço chamou o cliente com o ID esperado.
        verify(jsonPlaceholderClient).findPostById(9999L);
    }

    @Test
    void findPostById_whenExternalApiReturnsOther4xx_shouldRethrowExternalApiClientException() {

        // Prepara uma excepção que representa uma resposta HTTP 400.
        ExternalApiClientException externalException =
                new ExternalApiClientException(
                        400,
                        "A API externa rejeitou o pedido.",
                        null
                );

        // Configura o cliente simulado para lançar a excepção.
        when(jsonPlaceholderClient.findPostById(1L))
                .thenThrow(externalException);

        // Verifica se o serviço propaga a mesma excepção recebida.
        assertThatThrownBy(() -> postService.findPostById(1L))
                .isSameAs(externalException);

        // Confirma que o cliente foi chamado com o ID esperado.
        verify(jsonPlaceholderClient).findPostById(1L);
    }

    @Test
    void findPostById_whenExternalApiReturns503_shouldRethrowExternalApiServerException() {

        // Prepara uma excepção que representa uma resposta HTTP 503.
        ExternalApiServerException externalException =
                new ExternalApiServerException(
                        503,
                        "A API externa encontrou um problema ao processar o pedido.",
                        null
                );

        // Configura o cliente simulado para lançar essa excepção.
        when(jsonPlaceholderClient.findPostById(1L))
                .thenThrow(externalException);

        // Verifica se o serviço propaga exactamente a mesma excepção.
        assertThatThrownBy(() -> postService.findPostById(1L))
                .isSameAs(externalException);

        // Confirma que o cliente foi chamado com o ID esperado.
        verify(jsonPlaceholderClient).findPostById(1L);
    }

    @Test
    void findPostById_whenExternalApiConnectionFails_shouldRethrowExternalApiConnectionException() {

        // Prepara uma excepção que representa uma falha de comunicação.
        ExternalApiConnectionException externalException =
                new ExternalApiConnectionException(
                        "Não foi possível estabelecer comunicação com a API externa.",
                        null
                );

        // Configura o cliente simulado para lançar essa excepção.
        when(jsonPlaceholderClient.findPostById(1L))
                .thenThrow(externalException);

        // Verifica se o serviço propaga exactamente a mesma excepção.
        assertThatThrownBy(() -> postService.findPostById(1L))
                .isSameAs(externalException);

        // Confirma que o cliente foi chamado com o ID esperado.
        verify(jsonPlaceholderClient).findPostById(1L);
    }
}