package br.com.senai.chamados.dto;

import br.com.senai.chamados.entity.Categoria;
import br.com.senai.chamados.entity.Chamado;
import br.com.senai.chamados.enums.Prioridade;
import br.com.senai.chamados.enums.StatusChamado;

import java.time.LocalDateTime;

public record ChamadoResponseDTO(
        Long id, String titulo, String descricao, String local,
        Prioridade prioridade, StatusChamado status,
        LocalDateTime dataAbertura, CategoriaResumoDTO categoria
) {
    public static ChamadoResponseDTO from(Chamado c) {
        Categoria cat = c.getCategoria();
        return new ChamadoResponseDTO(
                c.getId(),
                c.getTitulo(),
                c.getDescricao(),
                c.getLocal(),
                c.getPrioridade(),
                c.getStatus(),
                c.getDataAbertura(),
                new CategoriaResumoDTO(cat.getId(), cat.getNome()));
    }
}
