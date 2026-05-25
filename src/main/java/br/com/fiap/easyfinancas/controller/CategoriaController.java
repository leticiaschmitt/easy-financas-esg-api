package br.com.fiap.easyfinancas.controller;

import br.com.fiap.easyfinancas.dto.AtualizarCategoriaRequest;
import br.com.fiap.easyfinancas.dto.CriarCategoriaRequest;
import br.com.fiap.easyfinancas.model.Categoria;
import br.com.fiap.easyfinancas.service.CategoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @Operation(
            summary = "Listar categorias",
            description = "Retorna todas as categorias cadastradas no sistema."
    )
    @ApiResponse(responseCode = "200", description = "Categorias listadas com sucesso")
    @GetMapping
    public List<Categoria> listar() {
        return categoriaService.listar();
    }

    @Operation(
            summary = "Buscar categoria por ID",
            description = "Retorna os dados de uma categoria específica."
    )
    @ApiResponse(responseCode = "200", description = "Categoria encontrada com sucesso")
    @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    @GetMapping("/{id}")
    public Categoria buscarPorId(@PathVariable Long id) {
        return categoriaService.buscarPorId(id);
    }

    @Operation(
            summary = "Cadastrar categoria",
            description = "Cria uma nova categoria no sistema."
    )
    @ApiResponse(responseCode = "201", description = "Categoria criada com sucesso")
    @PostMapping
    public ResponseEntity<Categoria> criar(@RequestBody @Valid CriarCategoriaRequest request) {

        Categoria categoria = categoriaService.criar(request);

        return ResponseEntity
                .created(URI.create("/categorias/" + categoria.getId()))
                .body(categoria);
    }

    @Operation(
            summary = "Atualizar categoria",
            description = "Atualiza os dados de uma categoria existente."
    )
    @ApiResponse(responseCode = "200", description = "Categoria atualizada com sucesso")
    @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    @PutMapping("/{id}")
    public Categoria atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizarCategoriaRequest request
    ) {
        return categoriaService.atualizar(id, request);
    }

    @Operation(
            summary = "Excluir categoria",
            description = "Remove uma categoria do sistema."
    )
    @ApiResponse(responseCode = "204", description = "Categoria removida com sucesso")
    @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {

        categoriaService.remover(id);

        return ResponseEntity.noContent().build();
    }
}