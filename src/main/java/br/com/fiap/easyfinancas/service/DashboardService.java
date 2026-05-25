package br.com.fiap.easyfinancas.service;

import br.com.fiap.easyfinancas.dto.DashboardResumoResponseDTO;
import br.com.fiap.easyfinancas.enums.TipoMovimentacao;
import br.com.fiap.easyfinancas.model.Usuario;
import br.com.fiap.easyfinancas.repository.MovimentacaoRepository;
import br.com.fiap.easyfinancas.security.UsuarioAutenticadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final UsuarioAutenticadoService usuarioAutenticadoService;

    public DashboardResumoResponseDTO resumo() {
        Usuario usuario = usuarioAutenticadoService.getUsuarioLogado();

        BigDecimal totalReceitas =
                movimentacaoRepository.somarPorTipoEUsuario(TipoMovimentacao.RECEITA, usuario.getId());

        BigDecimal totalDespesas =
                movimentacaoRepository.somarPorTipoEUsuario(TipoMovimentacao.DESPESA, usuario.getId());

        BigDecimal saldoAtual = totalReceitas.subtract(totalDespesas);

        return new DashboardResumoResponseDTO(
                saldoAtual,
                totalReceitas,
                totalDespesas
        );
    }
}