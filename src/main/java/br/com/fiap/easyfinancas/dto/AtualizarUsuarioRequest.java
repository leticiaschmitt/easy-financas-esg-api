package br.com.fiap.easyfinancas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AtualizarUsuarioRequest(
        @NotBlank(message = "O nome é obrigatório.")
        String nome,

        @NotNull(message = "O saldo é obrigatório.")
        BigDecimal saldo
) {
}