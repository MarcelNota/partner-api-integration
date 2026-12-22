package com.marcelnota.mz.partner_api_integration.controller;

import com.marcelnota.mz.partner_api_integration.dto.external.PostResponse;
import com.marcelnota.mz.partner_api_integration.service.PostService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller responsável por disponibilizar endpoints REST
 * para consultar publicações através da nossa aplicação.
 *
 * Recebe pedidos HTTP e delega a lógica de integração
 * ao PostService.
 */
@RestController
@RequestMapping("/api/posts")
public class PostController {

    // Serviço responsável pela comunicação com a API externa.
    private final PostService postService;

    /**
     * Injecção de dependência através do construtor.
     *
     * O Spring disponibiliza automaticamente o PostService
     * já registado como componente da aplicação.
     */
    public PostController(PostService postService) {
        this.postService = postService;
    }

    /**
     * Consulta uma publicação pelo seu identificador.
     *
     * @param id identificador da publicação.
     * @return dados da publicação em formato JSON.
     */
    @GetMapping("/{id}")
    public PostResponse getPostById(@PathVariable Long id) {

        return postService.findPostById(id);
    }
}