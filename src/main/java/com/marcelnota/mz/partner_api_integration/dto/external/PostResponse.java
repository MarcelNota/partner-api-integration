package com.marcelnota.mz.partner_api_integration.dto.external;

/**
 * Representa a resposta JSON recebida da API externa
 * JSONPlaceholder, no recurso /posts/{id}.
 *
 * Esta classe permite converter os dados JSON
 * num objecto Java através dos conversores do Spring.
 */
public record PostResponse(

        // Identificador do utilizador que criou a publicação.
        Long userId,

        // Identificador da publicação.
        Long id,

        // Título da publicação.
        String title,

        // Conteúdo da publicação.
        String body

) {
}