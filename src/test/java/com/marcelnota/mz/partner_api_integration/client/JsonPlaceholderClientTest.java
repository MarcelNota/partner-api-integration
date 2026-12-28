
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
}
