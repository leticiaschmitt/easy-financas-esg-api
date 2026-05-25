package br.com.fiap.easyfinancas.security;

public record LoginRequest(
        String email,
        String senha
) {
}