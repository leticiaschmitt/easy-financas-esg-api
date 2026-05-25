package br.com.fiap.easyfinancas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CriarUsuarioRequest(

        @NotBlank(message = "O nome é obrigatório.")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório.")
        @Email(message = "Informe um e-mail válido.")
        String email,

        @NotNull(message = "O saldo é obrigatório.")
        BigDecimal saldo,

        @NotBlank(message = "A senha é obrigatória.")
        String senha
) {
}