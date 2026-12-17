# backend-practice — Evolução

Histórico de commits do projeto, do mais recente para o mais antigo, com um
resumo do que cada commit adicionou, removeu ou alterou. Atualizado
automaticamente a cada sincronização.

## 17/12/2026 — `054c242` implementa CRUD basico de categorias

Segundo recurso da API: categorias entram seguindo o mesmo padrão de produtos.

- **Adicionou**: `CategoriaController` (POST, GET e GET por nome),
  `CategoriaService`, `CategoriaRepository`, entidade `Categoria` e DTOs
  `CategoriaRequestDTO` / `CategoriaResponseDTO`.
- **Reorganizou**: DTOs de produto saíram de `dto/` para `dto/produto/`,
  abrindo espaço para `dto/categoria/`.
- **Alterou**: imports ajustados em `ProdutoController` e `ProdutoService`.

## 17/12/2026 — `39fa945` implementa busca por ID

- **Adicionou**: endpoint `GET /produtos/{id}` no `ProdutoController` e a
  busca correspondente no `ProdutoService` (+29 linhas).

## 15/12/2026 — `a8bbbcd` adiciona metodo GET para listar produtos

- **Adicionou**: endpoint `GET /produtos` no `ProdutoController` e a listagem
  no `ProdutoService` (+22 linhas).

## 15/12/2026 — `0b6ded8` commit inicial: arquitetura e metodo POST feitos

Nasce o projeto já com a arquitetura em camadas completa para produtos.

- **Adicionou**: projeto Spring Boot com Maven (`pom.xml`, wrapper),
  `ProdutosApplication`, e a primeira fatia vertical inteira:
  `ProdutoController` com POST, `ProdutoService`, `ProdutoRepository`,
  entidade `Produto` e DTOs de entrada/saída.
- **Configurou**: H2 em memória e JPA/Hibernate em `application.properties`.
