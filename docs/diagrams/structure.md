# backend-practice — Estrutura de pastas e arquivos

Árvore do projeto gerada automaticamente a cada sincronização.

```
backend-practice/
├── .gitattributes
├── .gitignore
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
├── mvnw
├── mvnw.cmd
├── pom.xml
├── docs/
│   ├── context/
│   │   ├── evolution.md
│   │   └── project-context.md
│   └── diagrams/
│       ├── diagram.svg
│       └── structure.md
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── axio/
    │   │           └── produtos/
    │   │               ├── ProdutosApplication.java
    │   │               ├── controller/
    │   │               │   ├── CategoriaController.java
    │   │               │   └── ProdutoController.java
    │   │               ├── dto/
    │   │               │   ├── categoria/
    │   │               │   │   ├── CategoriaRequestDTO.java
    │   │               │   │   └── CategoriaResponseDTO.java
    │   │               │   └── produto/
    │   │               │       ├── ProdutoRequestDTO.java
    │   │               │       └── ProdutoResponseDTO.java
    │   │               ├── model/
    │   │               │   ├── Categoria.java
    │   │               │   └── Produto.java
    │   │               ├── repository/
    │   │               │   ├── CategoriaRepository.java
    │   │               │   └── ProdutoRepository.java
    │   │               └── service/
    │   │                   ├── CategoriaService.java
    │   │                   └── ProdutoService.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/
            └── com/
                └── axio/
                    └── produtos/
                        └── ProdutosApplicationTests.java
```
