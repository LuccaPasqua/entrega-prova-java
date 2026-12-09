package br.com.senai.chamados.service;

import br.com.senai.chamados.dto.CategoriaRequestDTO;
import br.com.senai.chamados.dto.CategoriaResponseDTO;
import br.com.senai.chamados.entity.Categoria;
import br.com.senai.chamados.exception.RecursoNaoEncontradoException;
import br.com.senai.chamados.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CategoriaResponseDTO cadastrar(CategoriaRequestDTO dto) {
        Categoria categoria = new Categoria();
        categoria.setNome(dto.nome());
        categoria.setDescricao(dto.descricao());
        return CategoriaResponseDTO.from(repository.save(categoria));
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponseDTO> listar() {
        return repository.findAll().stream().map(CategoriaResponseDTO::from).toList();
    }

    public Categoria buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada: " + id));
    }
}
