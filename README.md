# Catálogo de jogos

Aplicação acadêmica em Java para cadastrar, consultar, listar, atualizar preços e excluir jogos em um banco PostgreSQL. A interface opera pelo terminal. O código está separado em model, view, controller e DAO, com JDBC e consultas parametrizadas.

## Executar localmente

1. Instale JDK 17 ou superior, Maven e PostgreSQL.
2. Crie um banco chamado lojadegames e execute o script sql/schema.sql nele.
3. Defina a senha local em uma variável de ambiente DB_PASSWORD; opcionalmente ajuste DB_URL e DB_USER.
4. Execute:

       mvn compile exec:java

O pom.xml, o esquema SQL e a configuração por variáveis de ambiente foram adicionados para tornar o exercício original mais reproduzível. A compilação e a integração com PostgreSQL ainda precisam ser validadas nesta versão. Projeto acadêmico, não destinado a produção.