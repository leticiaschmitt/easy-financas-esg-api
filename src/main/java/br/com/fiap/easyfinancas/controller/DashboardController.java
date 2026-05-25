package br.com.fiap.easyfinancas.controller;

import br.com.fiap.easyfinancas.dto.DashboardResumoResponseDTO;
import br.com.fiap.easyfinancas.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @Operation(
            summary = "Resumo financeiro",
            description = "Retorna saldo atual, total de receitas e total de despesas."
    )
    @ApiResponse(responseCode = "200", description = "Resumo retornado com sucesso")
    @GetMapping("/resumo")
    public DashboardResumoResponseDTO resumo() {
        return dashboardService.resumo();
    }
}