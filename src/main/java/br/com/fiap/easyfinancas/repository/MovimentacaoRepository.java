package br.com.fiap.easyfinancas.repository;

import br.com.fiap.easyfinancas.enums.TipoMovimentacao;
import br.com.fiap.easyfinancas.model.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    List<Movimentacao> findByUsuarioId(Long usuarioId);

    @Query("""
            SELECT COALESCE(SUM(m.valor), 0)
            FROM Movimentacao m
            WHERE m.tipo = :tipo
            AND m.usuario.id = :usuarioId
            """)
    BigDecimal somarPorTipoEUsuario(TipoMovimentacao tipo, Long usuarioId);
}