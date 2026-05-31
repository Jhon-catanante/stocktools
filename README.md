# StockTools

Sistema de controle de estoque de ferramentas — APS 2026 · Backend Frameworks · UNG

## Equipe

| Nome | RA | Branch | Responsabilidade |
|------|----|--------|-----------------|
| João Victor Catanante | 28326815 | `dev/joao` | Backend Java — entidades, services, controllers |
| Wesley Nascimento Silva | 28325867 | `dev/wesley` | Banco MySQL — DDL, dados de teste, application-prod |
| Kaique Marques Reis | 28326534 | `dev/kaique` | Frontend — HTML, CSS, JavaScript |

## Como rodar (perfil dev — H2, sem instalar MySQL)

```bash
git clone <url-do-repo>
cd stocktools
./mvnw spring-boot:run
```

Acesse: http://localhost:8080  
H2 Console: http://localhost:8080/h2-console  
JDBC URL: `jdbc:h2:mem:stocktools`

## Como rodar com MySQL (perfil prod)

1. Wesley configura o `application-prod.properties` com as credenciais
2. Rodar com: `./mvnw spring-boot:run -Dspring-boot.run.profiles=prod`

## Fluxo de trabalho no Git

```bash
# Cada um trabalha na sua branch
git checkout dev/joao       # (troca para a sua branch)
git add .
git commit -m "feat: adiciona FerramentaService com CRUD"
git push origin dev/joao

# Quando terminar uma parte, avisar no grupo para mergear na main
```

## Estrutura do projeto

```
src/main/java/com/stocktools/
├── StockToolsApplication.java
├── config/         → SecurityConfig.java
├── domain/
│   ├── entity/     → Ferramenta, Categoria, Fornecedor, Responsavel,
│   │                  Emprestimo, ItemEmprestimo, Movimentacao, Operador
│   └── enums/      → StatusEmprestimo, TipoMovimentacao, PerfilOperador
├── repository/     → interfaces JpaRepository (João)
├── service/        → regras de negócio com @Transactional (João)
├── controller/     → endpoints REST @RestController (João)
├── dto/            → objetos de transferência (João)
└── exception/      → BusinessException, GlobalExceptionHandler (João)

src/main/resources/
├── application.properties          → perfil dev (H2) — commitar
└── application-prod.properties     → MySQL — NÃO commitar (.gitignore)

frontend/                           → Kaique
├── index.html
├── css/
└── js/

sql/                                → Wesley
├── schema.sql    → CREATE TABLEs
└── data.sql      → INSERT de dados de teste
```
