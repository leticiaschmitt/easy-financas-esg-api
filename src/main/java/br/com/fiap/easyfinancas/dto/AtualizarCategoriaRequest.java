package br.com.fiap.easyfinancas.dto;

import jakarta.validation.constraints.NotBlank;

public record AtualizarCategoriaRequest(
        @NotBlank(message = "O nome da categoria é obrigatório.")
        String nome,

        @NotBlank(message = "O tipo da categoria é obrigatório.")
        String tipo,

        String descricao,

        String indicadorEsg
) {
}