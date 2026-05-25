# Easy Finanças ESG API

API RESTful desenvolvida com Java + Spring Boot para gerenciamento financeiro sustentável, alinhada aos princípios ESG (Environmental, Social and Governance).

O projeto foi desenvolvido como atividade acadêmica da FIAP na disciplina de Microsserviços com Spring Boot, aplicando conceitos modernos de arquitetura REST, autenticação JWT, integração com banco Oracle, migrations com Flyway, documentação Swagger/OpenAPI e conteinerização com Docker.

---

# Visão Geral do Projeto

O Easy Finanças ESG foi criado com o objetivo de oferecer uma solução moderna para controle financeiro pessoal com foco em organização, segurança, rastreabilidade e conscientização financeira.

A aplicação permite que usuários:

* realizem cadastro e autenticação segura;
* gerenciem categorias financeiras;
* registrem receitas e despesas;
* acompanhem indicadores financeiros;
* visualizem dashboard resumido;
* mantenham controle individual das informações;
* utilizem uma API segura baseada em JWT.

Além da proposta funcional, o projeto também busca aplicar boas práticas de desenvolvimento backend utilizadas no mercado corporativo.

---

# Contexto ESG do Projeto

O projeto está diretamente relacionado ao conceito ESG (Environmental, Social and Governance), principalmente no pilar:

# Governance (Governança)

A aplicação promove:

* organização financeira;
* rastreabilidade de movimentações;
* transparência de informações;
* controle financeiro consciente;
* segurança de acesso;
* segregação de dados por usuário autenticado;
* responsabilidade financeira pessoal.

Além disso, o projeto também possui impacto indireto nos pilares:

## Social

* incentivo à educação financeira;
* inclusão financeira digital;
* acesso simplificado ao controle financeiro.

## Environmental

Embora o foco principal seja governança financeira, o projeto permite categorizações relacionadas a consumo consciente, sustentabilidade financeira e gastos responsáveis.

---

# Objetivo Acadêmico

O objetivo desta atividade foi desenvolver um microsserviço RESTful completo utilizando Spring Boot, aplicando:

* arquitetura em camadas;
* segurança com Spring Security;
* autenticação JWT;
* integração com Oracle Database;
* migrations com Flyway;
* documentação Swagger/OpenAPI;
* Docker e Docker Compose;
* boas práticas REST;
* tratamento global de exceções;
* validações de entrada;
* separação de responsabilidades.

---

# Tecnologias Utilizadas

## ☕ Backend

* Java 17
* Spring Boot 4
* Spring Security
* Spring Data JPA
* Hibernate ORM
* JWT Authentication
* Maven

---

## 🗄️ Banco de Dados

* Oracle Database Free
* Oracle JDBC Driver
* Flyway Migration

---

## 📖 Documentação

* Swagger OpenAPI
* Springdoc OpenAPI

---

## 🐳 Infraestrutura

* Docker
* Docker Compose

---

# Arquitetura do Projeto

O projeto foi desenvolvido utilizando arquitetura em camadas.

```text
Controller → Service → Repository → Database
```

Cada camada possui responsabilidades específicas:

| Camada     | Responsabilidade           |
| ---------- | -------------------------- |
| Controller | Receber requisições HTTP   |
| Service    | Regras de negócio          |
| Repository | Comunicação com banco      |
| DTO        | Transferência de dados     |
| Security   | Autenticação/autorização   |
| Exception  | Tratamento global de erros |
| Model      | Entidades JPA              |

---

# Estrutura Completa do Projeto

```text
easy-financas-api/
│
├── .github/
├── .mvn/
├── .vscode/
│
├── src/
│   ├── main/
│   │
│   ├── java/
│   │   └── br/com/fiap/easyfinancas/
│   │
│   │       ├── config/
│   │       │   ├── OpenApiConfig.java
│   │       │   └── SecurityConfig.java
│   │       │
│   │       ├── controller/
│   │       │   ├── AuthController.java
│   │       │   ├── CategoriaController.java
│   │       │   ├── DashboardController.java
│   │       │   ├── MovimentacaoController.java
│   │       │   └── UsuarioController.java
│   │       │
│   │       ├── dto/
│   │       │   ├── AtualizarCategoriaRequest.java
│   │       │   ├── AtualizarUsuarioRequest.java
│   │       │   ├── CriarCategoriaRequest.java
│   │       │   ├── CriarUsuarioRequest.java
│   │       │   ├── DashboardResumoResponseDTO.java
│   │       │   ├── MovimentacaoRequestDTO.java
│   │       │   └── MovimentacaoResponseDTO.java
│   │       │
│   │       ├── enums/
│   │       │   └── TipoMovimentacao.java
│   │       │
│   │       ├── exception/
│   │       │   ├── ErroResponse.java
│   │       │   ├── GlobalExceptionHandler.java
│   │       │   └── RecursoNaoEncontradoException.java
│   │       │
│   │       ├── model/
│   │       │   ├── Categoria.java
│   │       │   ├── Movimentacao.java
│   │       │   └── Usuario.java
│   │       │
│   │       ├── repository/
│   │       │   ├── CategoriaRepository.java
│   │       │   ├── MovimentacaoRepository.java
│   │       │   └── UsuarioRepository.java
│   │       │
│   │       ├── security/
│   │       │   ├── JwtAuthenticationFilter.java
│   │       │   ├── JwtService.java
│   │       │   ├── LoginRequest.java
│   │       │   ├── TokenResponse.java
│   │       │   ├── UsuarioAutenticadoService.java
│   │       │   └── UsuarioDetailsService.java
│   │       │
│   │       ├── service/
│   │       │   ├── CategoriaService.java
│   │       │   ├── DashboardService.java
│   │       │   ├── MovimentacaoService.java
│   │       │   └── UsuarioService.java
│   │       │
│   │       └── EasyFinancasApiApplication.java
│   │
│   └── resources/
│       ├── application.properties
│       │
│       ├── db/
│       │   └── migration/
│       │       ├── V1__create_table_usuario.sql
│       │       ├── V2__create_table_categoria.sql
│       │       ├── V3__create_table_movimentacao.sql
│       │       └── V4__add_senha_usuario.sql
│       │
│       ├── static/
│       └── templates/
│
├── src/test/
│   └── java/br/com/fiap/easyfinancas/
│       └── EasyFinancasApiApplicationTests.java
│
├── docker-compose.yml
├── Dockerfile
├── pom.xml
├── mvnw
├── mvnw.cmd
├── README.md
└── HELP.md
```

---

# Segurança da Aplicação

A aplicação utiliza autenticação JWT (JSON Web Token) com Spring Security.

## Recursos implementados

* autenticação stateless;
* geração de token JWT;
* proteção de endpoints;
* filtro JWT customizado;
* autenticação via Bearer Token;
* PasswordEncoder BCrypt;
* controle de acesso baseado em autenticação.

---

# Fluxo de Autenticação

## 1️⃣ Usuário realiza login

```http
POST /auth/login
```

## 2️⃣ API valida credenciais

A autenticação é realizada utilizando Spring Security + AuthenticationManager.

---

## 3️⃣ Token JWT é gerado

Exemplo:

```json
{
  "token": "eyJhbGciOiJIUzM4NCJ9..."
}
```

---

## 4️⃣ Usuário envia token nas próximas requisições

Header:

```text
Authorization: Bearer TOKEN
```

---

# Regras de Segurança

## Endpoints públicos

* `/auth/login`
* `/swagger-ui/**`
* `/v3/api-docs/**`

## Endpoints protegidos

Todos os demais endpoints exigem autenticação JWT válida.

---

# Banco de Dados Oracle

O projeto utiliza Oracle Database Free executando em container Docker.

## Credenciais padrão

| Configuração | Valor        |
| ------------ | ------------ |
| Database     | FREEPDB1     |
| Usuário      | easyfinancas |
| Senha        | easyfinancas |
| Porta        | 1521         |

---

# Flyway Migration

O Flyway é responsável pelo versionamento do banco de dados.

As migrations são executadas automaticamente ao iniciar a aplicação.

## Localização

```text
src/main/resources/db/migration
```

## Exemplos de migrations utilizadas

* criação da tabela de usuários;
* criação da tabela de categorias;
* criação da tabela de movimentações;
* inclusão de coluna de senha;
* ajustes estruturais do banco.

---

# Docker

O projeto foi totalmente preparado para execução em containers.

---

# Dockerfile

Responsável por:

* build da aplicação;
* empacotamento do JAR;
* execução da API Spring Boot.

---

# Docker Compose

O docker-compose realiza automaticamente:

* inicialização do Oracle Database;
* inicialização da API;
* comunicação entre containers;
* configuração das variáveis de ambiente.

---

# 🚀 Como Executar o Projeto

# Pré-requisitos

Necessário possuir instalado:

* Docker
* Docker Compose
* Java 17
* Maven

---

# Executando com Docker Compose

## Subir containers

```bash
docker compose up --build
```

---

## Containers iniciados

| Container         | Função          |
| ----------------- | --------------- |
| oracle-db         | Banco Oracle    |
| easy-financas-api | API Spring Boot |

---

# Acessos da Aplicação

## Swagger

```text
http://localhost:8080/swagger-ui/index.html
```

---

## API Base

```text
http://localhost:8080
```

---

# Autenticação JWT

## Endpoint de Login

```http
POST /auth/login
```

---

## Exemplo Request

```json
{
  "email": "leticia@email.com",
  "senha": "123456"
}
```

---

## Exemplo Response

```json
{
  "token": "eyJhbGciOiJIUzM4NCJ9..."
}
```

---

# Como utilizar o token no Swagger

1. Realizar login
2. Copiar token JWT
3. Clicar em "Authorize"
4. Informar:

```text
Bearer SEU_TOKEN
```

5. Autorizar

---

# Endpoints Disponíveis

# Usuários

| Método | Endpoint       | Descrição         |
| ------ | -------------- | ----------------- |
| POST   | /usuarios      | Criar usuário     |
| GET    | /usuarios      | Listar usuários   |
| GET    | /usuarios/{id} | Buscar usuário    |
| PUT    | /usuarios/{id} | Atualizar usuário |
| DELETE | /usuarios/{id} | Remover usuário   |

---

# Categorias

| Método | Endpoint         | Descrição           |
| ------ | ---------------- | ------------------- |
| POST   | /categorias      | Criar categoria     |
| GET    | /categorias      | Listar categorias   |
| GET    | /categorias/{id} | Buscar categoria    |
| PUT    | /categorias/{id} | Atualizar categoria |
| DELETE | /categorias/{id} | Remover categoria   |

---

# Movimentações

| Método | Endpoint            | Descrição              |
| ------ | ------------------- | ---------------------- |
| POST   | /movimentacoes      | Criar movimentação     |
| GET    | /movimentacoes      | Listar movimentações   |
| GET    | /movimentacoes/{id} | Buscar movimentação    |
| PUT    | /movimentacoes/{id} | Atualizar movimentação |
| DELETE | /movimentacoes/{id} | Remover movimentação   |

---

# Dashboard

| Método | Endpoint          | Descrição         |
| ------ | ----------------- | ----------------- |
| GET    | /dashboard/resumo | Resumo financeiro |

---

# Exemplo Dashboard

```json
{
  "saldoAtual": 5000,
  "totalReceitas": 8000,
  "totalDespesas": 3000
}
```

---

# Exemplos de Teste

## Criar usuário

```http
POST /usuarios
```

```json
{
  "nome": "Letícia",
  "email": "leticia@email.com",
  "senha": "123456",
  "saldo": 5000
}
```

---

## Criar categoria

```http
POST /categorias
```

```json
{
  "nome": "Alimentação ESG",
  "descricao": "Categoria para gastos conscientes",
  "tipo": "DESPESA"
}
```

---

## Criar movimentação

```http
POST /movimentacoes
```

```json
{
  "descricao": "Compra mercado",
  "valor": 150,
  "dataMovimentacao": "2026-05-25",
  "tipo": "DESPESA",
  "categoriaId": 1
}
```

---

# Tratamento Global de Exceções

O projeto implementa tratamento global utilizando:

```java
@RestControllerAdvice
```

## Tratamentos implementados

* recurso não encontrado;
* erros de validação;
* regras de negócio;
* erros de autenticação;
* erros de acesso.

---

# Validações

A aplicação utiliza Bean Validation.

Exemplos:

* campos obrigatórios;
* e-mail válido;
* valores nulos;
* validações de entrada.

---

# Conceitos Aplicados

Durante o desenvolvimento foram aplicados:

* REST API
* Microsserviços
* Spring Boot
* Spring Security
* JWT
* Docker
* Docker Compose
* Oracle Database
* Flyway
* Swagger/OpenAPI
* DTO Pattern
* Layered Architecture
* JPA/Hibernate
* Exception Handler
* Bean Validation
* Stateless Authentication

---

# Diferenciais Técnicos do Projeto

O projeto vai além do CRUD básico solicitado na atividade.

## Funcionalidades implementadas

✅ autenticação JWT  
✅ dashboard financeiro  
✅ segregação de movimentações por usuário  
✅ Docker Compose completo  
✅ migrations automatizadas  
✅ Swagger integrado  
✅ proteção de endpoints  
✅ arquitetura em camadas  
✅ tratamento global de exceções  
✅ Oracle Database real  
✅ documentação OpenAPI  
✅ API RESTful completa

---

# Testes da API

Os testes podem ser realizados utilizando:

* Swagger
* Postman
* Insomnia

A collection Postman acompanha a entrega do projeto.

---

# Melhorias Futuras

Possíveis evoluções futuras:

* refresh token;
* controle de permissões (roles);
* paginação;
* filtros avançados;
* relatórios financeiros;
* gráficos;
* frontend React;
* deploy em nuvem;
* microsserviços independentes;
* integração com IA financeira.

---

# Aprendizados Aplicados

Durante o desenvolvimento foram aprofundados conhecimentos em:

* desenvolvimento backend;
* arquitetura REST;
* segurança de APIs;
* autenticação JWT;
* integração com banco Oracle;
* conteinerização;
* versionamento de banco;
* boas práticas de microsserviços.

---

# Desenvolvido por

Projeto acadêmico desenvolvido para a FIAP na disciplina de Microsserviços com Spring Boot.

## Integrante

| Nome | RM |
|---|---|
| Letícia Schmitt Rocha | RM562713 |

---

# Instituição

FIAP — Faculdade de Informática e Administração Paulista

Curso: Análise e Desenvolvimento de Sistemas

Disciplina: Microsserviços com Spring Boot

---

# Status do Projeto

✔️ API REST funcional  
✔️ Oracle Database funcional  
✔️ JWT Authentication funcional  
✔️ Swagger/OpenAPI funcional  
✔️ Docker funcional  
✔️ Docker Compose funcional  
✔️ Flyway Migration funcional  
✔️ Dashboard financeiro funcional  
✔️ CRUD completo  
✔️ Endpoints protegidos  
✔️ Segurança implementada  
✔️ Arquitetura em camadas aplicada  
✔️ Microsserviço RESTful completo  
✔️ Projeto pronto para entrega