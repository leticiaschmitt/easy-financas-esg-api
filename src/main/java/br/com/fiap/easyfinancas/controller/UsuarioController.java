package br.com.fiap.easyfinancas.controller;

import br.com.fiap.easyfinancas.dto.AtualizarUsuarioRequest;
import br.com.fiap.easyfinancas.dto.CriarUsuarioRequest;
import br.com.fiap.easyfinancas.model.Usuario;
import br.com.fiap.easyfinancas.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Operation(
            summary = "Listar usuários",
            description = "Retorna todos os usuários cadastrados no sistema."
    )
    @ApiResponse(responseCode = "200", description = "Usuários listados com sucesso")
    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listar();
    }

    @Operation(
            summary = "Buscar usuário por ID",
            description = "Retorna os dados de um usuário específico."
    )
    @ApiResponse(responseCode = "200", description = "Usuário encontrado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @GetMapping("/{id}")
    public Usuario buscarPorId(@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }

    @Operation(
            summary = "Cadastrar usuário",
            description = "Cria um novo usuário no sistema."
    )
    @ApiResponse(responseCode = "201", description = "Usuário criado com sucesso")
    @PostMapping
    public ResponseEntity<Usuario> criar(@RequestBody @Valid CriarUsuarioRequest request) {

        Usuario usuario = usuarioService.criar(request);

        return ResponseEntity
                .created(URI.create("/usuarios/" + usuario.getId()))
                .body(usuario);
    }

    @Operation(
            summary = "Atualizar usuário",
            description = "Atualiza os dados de um usuário existente."
    )
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @PutMapping("/{id}")
    public Usuario atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizarUsuarioRequest request
    ) {
        return usuarioService.atualizar(id, request);
    }

    @Operation(
            summary = "Excluir usuário",
            description = "Remove um usuário do sistema."
    )
    @ApiResponse(responseCode = "204", description = "Usuário removido com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {

        usuarioService.remover(id);

        return ResponseEntity.noContent().build();
    }
}