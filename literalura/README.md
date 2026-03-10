📚 LiterAlura - Catálogo de Livros
O LiterAlura é um sistema de catálogo de livros que consome dados da API Gutendex (Projeto Gutenberg) e os armazena em um banco de dados relacional PostgreSQL. O objetivo é permitir a busca de livros por título e a gestão de um acervo pessoal de autores e obras.

🚀 Funcionalidades
Busca de livros por título: Consulta a API Gutendex e salva automaticamente o livro e seu autor no banco de dados.

Listagem de livros: Exibe todos os livros registrados no banco de dados.

Listagem de autores: Exibe todos os autores salvos.

Filtro de autores vivos: Busca autores que estavam vivos em um ano específico informado pelo usuário.

Filtro por idioma: Lista os livros salvos de acordo com a sigla do idioma (ex: en, pt, es).

🛠️ Tecnologias Utilizadas
Java 17

Spring Boot 3

Spring Data JPA (Persistência de dados)

PostgreSQL (Banco de dados relacional)

Jackson (Desserialização de JSON)

RestTemplate (Consumo de API externa)

📋 Como Rodar o Projeto
1. Pré-requisitos
   Java 17+ instalado.

PostgreSQL rodando localmente.

Uma IDE (IntelliJ ou VS Code).

2. Configuração do Banco de Dados
   Crie um banco de dados no PostgreSQL e configure o arquivo src/main/resources/application.properties:

Properties
spring.datasource.url=jdbc:postgresql://localhost:5432/nome_do_seu_banco
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
3. Execução
   Execute a classe LiteraluraApplication.java através da sua IDE ou via terminal.

📖 Como Usar
Ao iniciar a aplicação, um menu interativo aparecerá no console:

Digite 1 para buscar um novo livro.

Digite o nome do livro (ex: Dom Quixote).

O sistema buscará na API e, se encontrar, salvará no seu banco de dados local.

🖋️ Autor
Desenvolvido por Daniel como parte do desafio Alura.