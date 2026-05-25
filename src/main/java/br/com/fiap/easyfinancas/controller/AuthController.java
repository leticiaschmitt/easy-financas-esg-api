package br.com.fiap.easyfinancas.controller;

import br.com.fiap.easyfinancas.security.JwtService;
import br.com.fiap.easyfinancas.security.LoginRequest;
import br.com.fiap.easyfinancas.security.TokenResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Operation(
            summary = "Realizar login",
            description = "Autentica um usuário cadastrado no banco e retorna um token JWT."
    )
    @ApiResponse(responseCode = "200", description = "Login realizado com sucesso")
    @PostMapping("/login")
    public TokenResponse login(@RequestBody LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.senha()
                )
        );

        String token = jwtService.gerarToken((UserDetails) authentication.getPrincipal());

        return new TokenResponse(token);
    }
}