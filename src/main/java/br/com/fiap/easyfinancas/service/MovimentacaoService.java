package br.com.fiap.easyfinancas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.fiap.easyfinancas.dto.MovimentacaoRequestDTO;
import br.com.fiap.easyfinancas.dto.MovimentacaoResponseDTO;
import br.com.fiap.easyfinancas.exception.RecursoNaoEncontradoException;
import br.com.fiap.easyfinancas.model.Categoria;
import br.com.fiap.easyfinancas.model.Movimentacao;
import br.com.fiap.easyfinancas.model.Usuario;
import br.com.fiap.easyfinancas.repository.CategoriaRepository;
import br.com.fiap.easyfinancas.repository.MovimentacaoRepository;
import br.com.fiap.easyfinancas.security.UsuarioAutenticadoService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final CategoriaRepository categoriaRepository;
    private final UsuarioAutenticadoService usuarioAutenticadoService;

    public MovimentacaoResponseDTO salvar(MovimentacaoRequestDTO dto) {
        Usuario usuario = usuarioAutenticadoService.getUsuarioLogado();
        Categoria categoria = buscarCategoria(dto.categoriaId());

        Movimentacao movimentacao = Movimentacao.builder()
                .descricao(dto.descricao())
                .valor(dto.valor())
                .dataMovimentacao(dto.dataMovimentacao())
                .tipo(dto.tipo())
                .usuario(usuario)
                .categoria(categoria)
                .build();

        return toResponseDTO(movimentacaoRepository.save(movimentacao));
    }

    public List<MovimentacaoResponseDTO> listar() {
        Usuario usuario = usuarioAutenticadoService.getUsuarioLogado();

        return movimentacaoRepository.findByUsuarioId(usuario.getId())
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public MovimentacaoResponseDTO buscarPorId(Long id) {
        return toResponseDTO(buscarMovimentacaoDoUsuarioLogado(id));
    }

    public MovimentacaoResponseDTO atualizar(Long id, MovimentacaoRequestDTO dto) {
        Movimentacao movimentacao = buscarMovimentacaoDoUsuarioLogado(id);
        Categoria categoria = buscarCategoria(dto.categoriaId());

        movimentacao.setDescricao(dto.descricao());
        movimentacao.setValor(dto.valor());
        movimentacao.setDataMovimentacao(dto.dataMovimentacao());
        movimentacao.setTipo(dto.tipo());
        movimentacao.setCategoria(categoria);

        return toResponseDTO(movimentacaoRepository.save(movimentacao));
    }

    public void deletar(Long id) {
        Movimentacao movimentacao = buscarMovimentacaoDoUsuarioLogado(id);
        movimentacaoRepository.delete(movimentacao);
    }

    private Categoria buscarCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada."));
    }

    private Movimentacao buscarMovimentacaoDoUsuarioLogado(Long id) {
        Usuario usuario = usuarioAutenticadoService.getUsuarioLogado();

        Movimentacao movimentacao = movimentacaoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Movimentação não encontrada."));

        if (!movimentacao.getUsuario().getId().equals(usuario.getId())) {
            throw new RecursoNaoEncontradoException("Movimentação não encontrada.");
        }

        return movimentacao;
    }

    private MovimentacaoResponseDTO toResponseDTO(Movimentacao movimentacao) {
        return new MovimentacaoResponseDTO(
                movimentacao.getId(),
                movimentacao.getDescricao(),
                movimentacao.getValor(),
                movimentacao.getDataMovimentacao(),
                movimentacao.getTipo()
        );
    }
}