package br.com.fiap.easyfinancas.dto;

import br.com.fiap.easyfinancas.enums.TipoMovimentacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MovimentacaoResponseDTO(

        Long id,
        String descricao,
        BigDecimal valor,
        LocalDate dataMovimentacao,
        TipoMovimentacao tipo

) {
}