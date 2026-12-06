# StockTools

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3-brightgreen?logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?logo=javascript&logoColor=black)

Sistema de controle de estoque e empréstimo de ferramentas, com cadastro de fornecedores,
responsáveis e histórico de movimentações.

## Contexto

Desenvolvi o StockTools em equipe como Atividade Prática Supervisionada (APS) da disciplina de
Backend Frameworks, no curso de Análise e Desenvolvimento de Sistemas da UNG, em 2026.

Fui responsável por todo o back-end em Java: modelagem das entidades JPA, regras de negócio nos
services, endpoints REST e tratamento global de erros. Também organizei o fluxo de trabalho da
equipe no Git, com uma branch por integrante e integração na `main`.

## Equipe

| Integrante | Responsabilidade |
|---|---|
| João Victor Catanante | Back-end Java: entidades, services, controllers, DTOs e tratamento de erros |
| Wesley Nascimento Silva | Banco de dados MySQL: DDL, dados de teste e configuração de produção |
| Kaique Marques Reis | Front-end: HTML, CSS e JavaScript |

## Stack

- Java 17, Spring Boot 3, Spring Data JPA, Spring Security, Bean Validation
- H2 em memória no perfil de desenvolvimento e MySQL no perfil de produção
- Front-end em HTML, CSS e JavaScript

## Domínio

| Entidade | Papel |
|---|---|
| `Ferramenta` | Item do estoque, com categoria e fornecedor |
| `Categoria` · `Fornecedor` | Cadastros de apoio |
| `Responsavel` | Quem retira as ferramentas |
| `Emprestimo` · `ItemEmprestimo` | Retirada de uma ou mais ferramentas, com status |
| `Movimentacao` | Histórico de entradas e saídas do estoque |
| `Operador` | Usuário do sistema, com perfil de acesso |

## Arquitetura

```
src/main/java/com/stocktools/
├── config/         segurança
├── domain/
│   ├── entity/     entidades JPA
│   └── enums/      StatusEmprestimo, TipoMovimentacao, PerfilOperador
├── repository/     Spring Data JPA
├── service/        regras de negócio com @Transactional
├── controller/     endpoints REST
├── dto/            objetos de transferência
└── exception/      BusinessException e GlobalExceptionHandler

src/main/resources/
├── application.properties        perfil de desenvolvimento (H2)
└── application-prod.properties   perfil de produção (MySQL, fora do versionamento)

frontend/   interface web
sql/        schema.sql e data.sql
```

## Execução local

```bash
./mvnw spring-boot:run                                  # perfil dev, H2 em memória
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod  # MySQL
```

Console do H2 em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:stocktools`).

## Autor

**João Victor Catanante**: [GitHub](https://github.com/Jhon-catanante)
