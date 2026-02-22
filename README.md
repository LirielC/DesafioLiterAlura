# LiterAlura - Catálogo de Livros

## 📚 Descrição

LiterAlura é um sistema de catálogo de livros desenvolvido em Java 17 com Spring Boot. O sistema consome a API [Gutendex](https://gutendex.com/) para buscar informações de livros e persiste os dados em um banco de dados PostgreSQL.

## 🚀 Tecnologias Utilizadas

- **Java 17** (LTS)
- **Spring Boot 3.2.2**
- **Spring Data JPA**
- **PostgreSQL 18**
- **Maven**
- **Jackson** (processamento JSON)

## ⚙️ Pré-requisitos

Antes de executar o projeto, certifique-se de ter instalado:

1. **Java 17** ou superior
2. **Maven** (gerenciador de dependências)
3. **PostgreSQL** (banco de dados)

## 🗄️ Configuração do Banco de Dados

### 1. Criar o banco de dados

Abra o terminal ou cliente PostgreSQL e execute:

```sql
CREATE DATABASE literalura;
```

### 2. Configurar as credenciais

As configurações do banco estão no arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5434/literalura
spring.datasource.username=postgres
spring.datasource.password=admin123
```

**Nota:** Ajuste a porta, usuário e senha conforme sua configuração do PostgreSQL. O usuário padrão do PostgreSQL é geralmente `postgres`.

## 📦 Como Executar

### 1. Clone ou baixe o projeto

### 2. Navegue até o diretório do projeto

```bash
cd DesafioLiteratura
```

### 3. Compile o projeto

```bash
mvn clean install
```

### 4. Execute a aplicação

```bash
mvn spring-boot:run
```

Ou execute diretamente o JAR:

```bash
java -jar target/literalura-1.0.0.jar
```

## 📋 Funcionalidades

O sistema apresenta um menu interativo com as seguintes opções:

### RF01 - Buscar livro pelo título
- Busca livros na API Gutendex
- Salva livro e autor no banco de dados
- Evita duplicações

### RF02 - Listar livros registrados
- Exibe todos os livros cadastrados
- Mostra título, autor, idioma e downloads

### RF03 - Listar autores registrados
- Exibe todos os autores cadastrados
- Mostra nome, anos de nascimento/falecimento
- Lista livros associados a cada autor

### RF04 - Listar autores vivos em determinado ano
- Permite informar um ano
- Lista autores que estavam vivos naquele período

### RF05 - Listar livros por idioma
- Suporta: Português (pt), Inglês (en), Espanhol (es), Francês (fr)
- Filtra livros pelo idioma escolhido

### RF06 - Menu interativo
- Interface clara e intuitiva no terminal
- Validação de entradas
- Mensagens de erro amigáveis

### RF07 - Top 10 livros mais baixados (Extra)
- Exibe ranking dos 10 livros mais populares

### RF08 - Estatísticas (Extra)
- Total de livros cadastrados
- Total de autores cadastrados
- Média de downloads

### RF09 - Buscar autor por nome (Extra)
- Busca parcial por nome
- Lista todos os autores encontrados

## 🎯 Exemplo de Uso

```
==================================================
*** LITERALURA - CATÁLOGO DE LIVROS ***
==================================================
1 - Buscar livro pelo título
2 - Listar livros registrados
3 - Listar autores registrados
4 - Listar autores vivos em determinado ano
5 - Listar livros por idioma
6 - Top 10 livros mais baixados
7 - Estatísticas
8 - Buscar autor por nome
0 - Sair
==================================================
Escolha uma opção: 1

--- BUSCAR LIVRO PELO TÍTULO ---
Digite o título do livro: Pride and Prejudice

✓ Livro encontrado e salvo com sucesso!
----- LIVRO -----
Título: Pride and Prejudice
Autor: Austen, Jane
Idioma: en
Número de downloads: 45678
-----------------
```

## 🏗️ Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/alura/literalura/
│   │   ├── LiteraluraApplication.java
│   │   ├── model/
│   │   │   ├── Autor.java
│   │   │   └── Livro.java
│   │   ├── repository/
│   │   │   ├── AutorRepository.java
│   │   │   └── LivroRepository.java
│   │   ├── service/
│   │   │   ├── GutendexService.java
│   │   │   ├── LivroService.java
│   │   │   └── AutorService.java
│   │   ├── dto/
│   │   │   ├── GutendexResponse.java
│   │   │   ├── LivroDTO.java
│   │   │   └── AutorDTO.java
│   │   ├── exception/
│   │   │   ├── LiteraluraException.java
│   │   │   ├── LivroNaoEncontradoException.java
│   │   │   └── ApiException.java
│   │   └── principal/
│   │       └── Principal.java
│   └── resources/
│       └── application.properties
└── test/
```

## 📊 Modelo de Dados

### Entidade Autor
- `id` (Long) - Chave primária
- `nome` (String) - Nome do autor
- `anoNascimento` (Integer) - Ano de nascimento
- `anoFalecimento` (Integer) - Ano de falecimento
- `livros` (List<Livro>) - Lista de livros do autor

### Entidade Livro
- `id` (Long) - Chave primária
- `titulo` (String) - Título do livro (único)
- `idioma` (String) - Código do idioma
- `numeroDownloads` (Integer) - Quantidade de downloads
- `autor` (Autor) - Autor do livro (ManyToOne)

## 🔧 Tratamento de Erros

O sistema possui tratamento robusto de erros:

- ✅ Validação de entradas do usuário
- ✅ Tratamento de exceções de rede
- ✅ Prevenção de duplicações
- ✅ Mensagens de erro claras em português
- ✅ Exceções customizadas para diferentes cenários

## 📝 Observações Importantes

1. **Banco de dados**: O banco `literalura` deve ser criado manualmente
2. **Tabelas**: Criadas automaticamente pelo Hibernate (ddl-auto=update)
3. **API Gutendex**: Não requer autenticação
4. **Conexão**: É necessária conexão com a internet para buscar livros
5. **Idiomas**: Os códigos são em lowercase (pt, en, es, fr)

## 🐛 Solução de Problemas

### Erro de conexão com o banco
- Verifique se o PostgreSQL está rodando
- Confirme a porta (padrão: 5432, neste projeto: 5434)
- Verifique usuário e senha no `application.properties`

### Erro ao buscar livros
- Verifique sua conexão com a internet
- A API Gutendex pode estar temporariamente indisponível
- Tente buscar outro título

### Erro ao compilar
- Certifique-se de estar usando Java 17+
- Execute `mvn clean install` antes de rodar

## 👨‍💻 Autor

Projeto desenvolvido como parte do Desafio LiterAlura - Alura

## 📄 Licença

Este projeto é de código aberto e está disponível para fins educacionais.
