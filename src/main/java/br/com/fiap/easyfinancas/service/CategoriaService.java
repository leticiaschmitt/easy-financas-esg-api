package br.com.fiap.easyfinancas.service;

import br.com.fiap.easyfinancas.dto.AtualizarCategoriaRequest;
import br.com.fiap.easyfinancas.dto.CriarCategoriaRequest;
import br.com.fiap.easyfinancas.exception.RecursoNaoEncontradoException;
import br.com.fiap.easyfinancas.model.Categoria;
import br.com.fiap.easyfinancas.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada."));
    }

    public Categoria criar(CriarCategoriaRequest request) {
        Categoria categoria = Categoria.builder()
                .nome(request.nome())
                .tipo(request.tipo())
                .descricao(request.descricao())
                .indicadorEsg(request.indicadorEsg())
                .build();

        return categoriaRepository.save(categoria);
    }

    public Categoria atualizar(Long id, AtualizarCategoriaRequest request) {
        Categoria categoria = buscarPorId(id);

        categoria.setNome(request.nome());
        categoria.setTipo(request.tipo());
        categoria.setDescricao(request.descricao());
        categoria.setIndicadorEsg(request.indicadorEsg());

        return categoriaRepository.save(categoria);
    }

    public void remover(Long id) {
        Categoria categoria = buscarPorId(id);
        categoriaRepository.delete(categoria);
    }
}