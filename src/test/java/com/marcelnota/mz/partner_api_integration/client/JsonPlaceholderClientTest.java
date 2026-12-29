
package com.marcelnota.mz.partner_api_integration.client;

import com.marcelnota.mz.partner_api_integration.config.RestClientConfig;
import com.marcelnota.mz.partner_api_integration.dto.external.PostResponse;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.restclient.test.autoconfigure.RestClientTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;


import com.marcelnota.mz.partner_api_integration.exception.ExternalApiClientException;

import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;

import com.marcelnota.mz.partner_api_integration.exception.ExternalApiServerException;

import com.marcelnota.mz.partner_api_integration.exception.ExternalApiConnectionException;

import java.io.IOException;

import static org.springframework.test.web.client.response.MockRestResponseCreators.withException;


@RestClientTest(JsonPlaceholderClient.class)
@Import(RestClientConfig.class)
class JsonPlaceholderClientTest {

    @Autowired
    private JsonPlaceholderClient jsonPlaceholderClient;

    @Autowired
    private MockRestServiceServer mockRestServiceServer;

    @Test
    void findPostById_whenApiReturns200_shouldReturnPostResponse() {

        // Simula a resposta que seria enviada pela API externa.
        mockRestServiceServer.expect(
                        requestTo("https://jsonplaceholder.typicode.com/posts/1"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess("""
                        {
                          "userId": 1,
                          "id": 1,
                          "title": "Publicacao de teste",
                          "body": "Conteudo de teste"
                        }
                        """, MediaType.APPLICATION_JSON));

        // Executa o método real do nosso cliente.
        PostResponse response = jsonPlaceholderClient.findPostById(1L);

        // Verifica se os dados recebidos foram convertidos correctamente.
        assertThat(response.userId()).isEqualTo(1L);
        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.title()).isEqualTo("Publicacao de teste");
        assertThat(response.body()).isEqualTo("Conteudo de teste");

        // Confirma que o pedido HTTP esperado foi efectivamente realizado.
        mockRestServiceServer.verify();
    }

    @Test
    void findPostById_whenApiReturns404_shouldThrowExternalApiClientException() {

        // Simula uma resposta HTTP 404 da API externa.
        mockRestServiceServer.expect(
                        requestTo("https://jsonplaceholder.typicode.com/posts/9999"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withStatus(HttpStatus.NOT_FOUND));

        // Verifica se o cliente lança a nossa excepção personalizada.
        assertThatThrownBy(() -> jsonPlaceholderClient.findPostById(9999L))
                .isInstanceOfSatisfying(ExternalApiClientException.class, exception -> {

                    // Confirma que o código HTTP original foi preservado.
                    assertThat(exception.getStatusCode()).isEqualTo(404);

                    // Confirma a mensagem definida pelo nosso cliente.
                    assertThat(exception).hasMessage(
                            "A API externa rejeitou o pedido.");
                });

        // Confirma que o pedido HTTP esperado foi realizado.
        mockRestServiceServer.verify();
    }

    @Test
    void findPostById_whenApiReturns503_shouldThrowExternalApiServerException() {

        // Simula uma resposta HTTP 503 da API externa.
        mockRestServiceServer.expect(
                        requestTo("https://jsonplaceholder.typicode.com/posts/1"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withStatus(HttpStatus.SERVICE_UNAVAILABLE));

        // Verifica se o cliente lança a excepção personalizada para erros 5xx.
        assertThatThrownBy(() -> jsonPlaceholderClient.findPostById(1L))
                .isInstanceOfSatisfying(ExternalApiServerException.class, exception -> {

                    // Confirma que o código HTTP original foi preservado.
                    assertThat(exception.getStatusCode()).isEqualTo(503);

                    // Confirma a mensagem definida pelo nosso cliente.
                    assertThat(exception).hasMessage(
                            "A API externa encontrou um problema ao processar o pedido.");
                });

        // Confirma que o pedido HTTP esperado foi realizado.
        mockRestServiceServer.verify();
    }

    @Test
    void findPostById_whenConnectionFails_shouldThrowExternalApiConnectionException() {

        // Simula uma falha de comunicação durante o pedido HTTP.
        mockRestServiceServer.expect(
                        requestTo("https://jsonplaceholder.typicode.com/posts/1"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withException(
                        new IOException("Falha de comunicação simulada para teste.")
                ));

        // Verifica se o cliente transforma a falha na excepção personalizada.
        assertThatThrownBy(() -> jsonPlaceholderClient.findPostById(1L))
                .isInstanceOfSatisfying(ExternalApiConnectionException.class, exception -> {

                    // Confirma a mensagem definida pelo nosso cliente.
                    assertThat(exception).hasMessage(
                            "Não foi possível estabelecer comunicação com a API externa.");
                });

        // Confirma que o pedido HTTP esperado foi realizado.
        mockRestServiceServer.verify();
    }
}
