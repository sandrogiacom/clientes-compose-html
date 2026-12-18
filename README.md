# Clientes CRUD com Spring Boot, Kotlin e Compose HTML

Projeto de exemplo para o artigo do **Guia do Java** demonstrando renderização Server-Side (SSR) tipada com `spring-compose-html`.

## Pré-requisitos

- Java 27+
- Gradle (ou Gradle Wrapper)
- Artefatos experimentais do `spring-compose-html` publicados localmente:

```bash
git clone https://github.com/sdeleuze/spring-compose-html.git
cd spring-compose-html
./gradlew publishToMavenLocal
```

## Executando o projeto

No diretório `clientes-compose-html`:

```bash
./gradlew bootRun
```

Acesse: `http://localhost:8080/clientes`

## Hot Reload em desenvolvimento

Em um segundo terminal, execute a compilação contínua:

```bash
./gradlew -t classes
```

Com o `spring-boot-devtools` configurado no `build.gradle.kts`, qualquer alteração nos componentes `@Composable` ou estilos `StyleSheet` será recompilada e recarregada automaticamente.

## Rotas disponíveis

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/clientes` | Lista todos os clientes cadastrados |
| `GET` | `/clientes/novo` | Exibe o formulário de cadastro |
| `GET` | `/clientes/{id}/editar` | Exibe o formulário de edição |
| `POST` | `/clientes/salvar` | Salva (cria ou atualiza) um cliente |
| `POST` | `/clientes/{id}/excluir` | Remove um cliente pelo ID |
