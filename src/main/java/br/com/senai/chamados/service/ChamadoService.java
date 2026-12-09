package br.com.senai.chamados.service;

import br.com.senai.chamados.dto.ChamadoAtualizacaoRequestDTO;
import br.com.senai.chamados.dto.ChamadoRequestDTO;
import br.com.senai.chamados.dto.ChamadoResponseDTO;
import br.com.senai.chamados.entity.Chamado;
import br.com.senai.chamados.enums.StatusChamado;
import br.com.senai.chamados.exception.RecursoNaoEncontradoException;
import br.com.senai.chamados.repository.ChamadoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository repository;
    private final CategoriaService categoriaService;

    public ChamadoService(ChamadoRepository repository, CategoriaService categoriaService) {
        this.repository = repository;
        this.categoriaService = categoriaService;
    }

    @Transactional
    public ChamadoResponseDTO cadastrar(ChamadoRequestDTO dto) {
        Chamado chamado = new Chamado();
        chamado.setTitulo(dto.titulo());
        chamado.setDescricao(dto.descricao());
        chamado.setLocal(dto.local());
        chamado.setPrioridade(dto.prioridade());
        chamado.setCategoria(categoriaService.buscarEntidade(dto.categoriaId()));
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
        return ChamadoResponseDTO.from(repository.save(chamado));
    }

    @Transactional(readOnly = true)
    public List<ChamadoResponseDTO> listar() {
        return repository.findAll().stream().map(ChamadoResponseDTO::from).toList();
    }

    @Transactional(readOnly = true)
    public ChamadoResponseDTO buscarPorId(Long id) {
        return ChamadoResponseDTO.from(buscarEntidade(id));
    }

    @Transactional
    public ChamadoResponseDTO atualizar(Long id, ChamadoAtualizacaoRequestDTO dto) {
        Chamado chamado = buscarEntidade(id);
        chamado.setTitulo(dto.titulo());
        chamado.setDescricao(dto.descricao());
        chamado.setLocal(dto.local());
        chamado.setPrioridade(dto.prioridade());
        chamado.setStatus(dto.status());
        chamado.setCategoria(categoriaService.buscarEntidade(dto.categoriaId()));
        return ChamadoResponseDTO.from(repository.save(chamado));
    }

    @Transactional
    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private Chamado buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado: " + id));
    }
}
