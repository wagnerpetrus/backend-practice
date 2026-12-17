# backend-practice — Contexto do projeto

> Repositório dedicado à prática de desenvolvimento backend, explorando Java,
> Spring Boot, APIs REST, POO, arquitetura em camadas e persistência de dados.

Laboratório de estudos de backend do Wagner: uma API REST de produtos e
categorias construída passo a passo, commit a commit, para praticar a
arquitetura em camadas na prática.

## Stack

- **Java 25**
- **Spring Boot 4.2.0** (spring-boot-starter-webmvc, spring-boot-starter-data-jpa)
- **H2** em memória (`jdbc:h2:mem:produtosdb`), console em `/h2-console`
- **Maven** (wrapper `mvnw` incluído)
- Pacote base: `com.axio.produtos`

## Arquitetura

Arquitetura em camadas clássica. Cada camada só conversa com a vizinha, e a
entidade nunca sai direto para o cliente: entra DTO, sai DTO.

```
HTTP Client
    │  requisição / resposta JSON
    ▼
Controller ──delega (RequestDTO)──► Service ──salva/consulta (Entity)──► Repository
    ▲                                  │                                   │
    └──── retorna ResponseDTO ─────────┘ ◄──── retorna Entity ─────────────┘
```

- **Controller** (`controller/`): recebe a requisição HTTP, delega para o
  service carregando o DTO de entrada e devolve o DTO de saída como JSON.
- **Service** (`service/`): regra de negócio; mapeia DTO ↔ entidade.
- **Repository** (`repository/`): persistência via Spring Data JPA.
- **DTOs** (`dto/produto/`, `dto/categoria/`): dados transportados entre
  controller e service (`*RequestDTO` na ida, `*ResponseDTO` na volta).
- **Entidades** (`model/`): dados transportados entre service e repository.

O diagrama completo, com ida e volta, está em
[`../diagrams/diagram.svg`](../diagrams/diagram.svg) e a árvore de pastas em
[`../diagrams/structure.md`](../diagrams/structure.md).

## Endpoints

### Produtos (`/produtos`)

| Método | Rota          | Descrição              |
|--------|---------------|------------------------|
| POST   | `/produtos`   | Cadastra um produto    |
| GET    | `/produtos`   | Lista os produtos      |
| GET    | `/produtos/{id}` | Busca produto por ID |

### Categorias (`/categorias`)

| Método | Rota               | Descrição                 |
|--------|--------------------|---------------------------|
| POST   | `/categorias`      | Cadastra uma categoria    |
| GET    | `/categorias`      | Lista as categorias       |
| GET    | `/categorias/{nome}` | Busca categorias por nome |

## Como rodar

```bash
./mvnw spring-boot:run
```

A API sobe na porta padrão do Spring Boot (8080) e o console do H2 fica em
`http://localhost:8080/h2-console`.

## Documentação automática

Esta pasta `docs/` é mantida automaticamente a cada sincronização do projeto:
`context/evolution.md` registra o histórico de commits e
`diagrams/` guarda o diagrama de arquitetura e a árvore de arquivos sempre
atualizados com o código.
