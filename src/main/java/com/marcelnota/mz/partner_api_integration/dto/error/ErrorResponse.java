package com.marcelnota.mz.partner_api_integration.dto.error;

import java.time.Instant;

/**
 * Representa a estrutura padronizada das respostas
 * de erro devolvidas pela nossa API REST.
 *
 * Permite comunicar informações importantes sobre
 * o erro de forma consistente e organizada.
 */
public record ErrorResponse(

        // Data e hora em que ocorreu o erro.
        Instant timestamp,

        // Código de estado HTTP.
        int status,

        // Descrição do estado HTTP.
        String error,

        // Mensagem explicativa do problema.
        String message,

        // Endpoint onde ocorreu o erro.
        String path

) {
}
