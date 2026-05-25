package br.com.fiap.easyfinancas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.easyfinancas.dto.MovimentacaoRequestDTO;
import br.com.fiap.easyfinancas.dto.MovimentacaoResponseDTO;
import br.com.fiap.easyfinancas.service.MovimentacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/movimentacoes")
@RequiredArgsConstructor
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    @Operation(
            summary = "Cadastrar movimentação",
            description = "Cria uma nova movimentação financeira no sistema."
    )
    @ApiResponse(responseCode = "201", description = "Movimentação criada com sucesso")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovimentacaoResponseDTO salvar(@RequestBody @Valid MovimentacaoRequestDTO dto) {
        return movimentacaoService.salvar(dto);
    }

    @Operation(
            summary = "Listar movimentações",
            description = "Retorna todas as movimentações financeiras cadastradas."
    )
    @ApiResponse(responseCode = "200", description = "Movimentações listadas com sucesso")
    @GetMapping
    public List<MovimentacaoResponseDTO> listar() {
        return movimentacaoService.listar();
    }

    @Operation(
            summary = "Buscar movimentação por ID",
            description = "Retorna os dados de uma movimentação financeira específica."
    )
    @ApiResponse(responseCode = "200", description = "Movimentação encontrada com sucesso")
    @ApiResponse(responseCode = "404", description = "Movimentação não encontrada")
    @GetMapping("/{id}")
    public MovimentacaoResponseDTO buscarPorId(@PathVariable Long id) {
        return movimentacaoService.buscarPorId(id);
    }

    @Operation(
            summary = "Atualizar movimentação",
            description = "Atualiza os dados de uma movimentação financeira existente."
    )
    @ApiResponse(responseCode = "200", description = "Movimentação atualizada com sucesso")
    @ApiResponse(responseCode = "404", description = "Movimentação não encontrada")
    @PutMapping("/{id}")
    public MovimentacaoResponseDTO atualizar(
            @PathVariable Long id,
            @RequestBody @Valid MovimentacaoRequestDTO dto
    ) {
        return movimentacaoService.atualizar(id, dto);
    }

    @Operation(
            summary = "Excluir movimentação",
            description = "Remove uma movimentação financeira do sistema."
    )
    @ApiResponse(responseCode = "204", description = "Movimentação excluída com sucesso")
    @ApiResponse(responseCode = "404", description = "Movimentação não encontrada")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        movimentacaoService.deletar(id);
    }
}