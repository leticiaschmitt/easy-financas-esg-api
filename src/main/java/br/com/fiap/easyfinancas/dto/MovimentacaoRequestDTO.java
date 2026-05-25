package br.com.fiap.easyfinancas.dto;

import br.com.fiap.easyfinancas.enums.TipoMovimentacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MovimentacaoRequestDTO(

        @NotBlank(message = "Descrição é obrigatória.")
        String descricao,

        @NotNull(message = "Valor é obrigatório.")
        @Positive(message = "Valor deve ser maior que zero.")
        BigDecimal valor,

        @NotNull(message = "Data da movimentação é obrigatória.")
        LocalDate dataMovimentacao,

        @NotNull(message = "Tipo da movimentação é obrigatório.")
        TipoMovimentacao tipo,

        @NotNull(message = "Categoria é obrigatória.")
        Long categoriaId

) {
}