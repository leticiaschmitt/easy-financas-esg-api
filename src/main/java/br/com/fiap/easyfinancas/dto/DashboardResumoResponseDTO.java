package br.com.fiap.easyfinancas.dto;

import java.math.BigDecimal;

public record DashboardResumoResponseDTO(
        BigDecimal saldoAtual,
        BigDecimal totalReceitas,
        BigDecimal totalDespesas
) {
}