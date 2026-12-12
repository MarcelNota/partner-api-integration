package com.marcelnota.mz.partner_api_integration.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Configura o cliente HTTP utilizado pela aplicação
 * para comunicar com a API externa JSONPlaceholder.
 *
 * Centraliza a configuração do endereço-base,
 * permitindo reutilizar o mesmo cliente noutras classes.
 */
@Configuration
public class RestClientConfig {

    // Endereço principal da API externa.
    private static final String API_BASE_URL =
            "https://jsonplaceholder.typicode.com";

    /**
     * Cria e disponibiliza um RestClient gerido pelo Spring.
     *
     * O Spring Boot fornece automaticamente o Builder,
     * já configurado com os conversores HTTP da aplicação.
     */
    @Bean
    public RestClient jsonPlaceholderRestClient(
            RestClient.Builder builder) {

        return builder
                .baseUrl(API_BASE_URL)
                .build();
    }
}
