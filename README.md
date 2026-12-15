# Catálogo de jogos | Java e PostgreSQL

[![CI](https://github.com/lipelixoxs/catalogo-jogos-java/actions/workflows/ci.yml/badge.svg)](https://github.com/lipelixoxs/catalogo-jogos-java/actions/workflows/ci.yml)

Aplicação acadêmica de terminal para gerenciamento de jogos, desenvolvida no contexto do curso Técnico em Informática do IFMS.

## Funcionalidades

Cadastro de jogos, consulta por ID, listagem, atualização de preço e exclusão. Os dados são persistidos no PostgreSQL via JDBC; as consultas do DAO usam parâmetros.

## Arquitetura

~~~mermaid
flowchart LR
    CLI[View / terminal] --> C[Controller]
    C --> D[DAO]
    D --> JDBC[ConnectionFactory / JDBC]
    JDBC --> DB[(PostgreSQL)]
    C --> M[Model Jogo]
    D --> M
~~~

~~~mermaid
erDiagram
    JOGO {
        int id PK
        string nome
        string genero
        decimal preco
        string plataforma
    }
~~~

## Executar

Requisitos: JDK 17+, Maven e PostgreSQL.

1. Crie o banco lojadegames e execute sql/schema.sql nele.
2. Configure DB_PASSWORD no ambiente; DB_URL e DB_USER são opcionais.
3. Execute mvn compile exec:java.

| Variável | Valor padrão |
| --- | --- |
| DB_URL | jdbc:postgresql://localhost:5432/lojadegames |
| DB_USER | postgres |
| DB_PASSWORD | Sem padrão; defina localmente |

## Qualidade e limites

A CI compila o projeto, cria um banco PostgreSQL temporário e verifica cadastro, busca, listagem, atualização de preço e exclusão por meio do menu. O esquema SQL, Maven e a configuração externa de senha foram adicionados durante a curadoria. Não é uma aplicação de produção; entradas inválidas e outros cenários ainda precisam de testes.

## English summary

Java command-line game catalog with MVC/DAO, JDBC and PostgreSQL. The CI workflow exercises basic CRUD operations against a disposable database.
