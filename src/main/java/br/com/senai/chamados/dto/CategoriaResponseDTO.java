package br.com.senai.chamados.dto;

import br.com.senai.chamados.entity.Categoria;

public record CategoriaResponseDTO(Long id, String nome, String descricao) {
    public static CategoriaResponseDTO from(Categoria c) {
        return new CategoriaResponseDTO(c.getId(), c.getNome(), c.getDescricao());
    }
}
