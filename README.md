# TaskFlow

**Simple Task Management System**

Aplicação web para gerenciamento individual de tarefas, desenvolvida com o objetivo de aplicar boas práticas de engenharia de software, desenvolvimento backend, frontend e cultura DevOps.

## Objetivo

Desenvolver uma aplicação simples para cadastrar, consultar, atualizar, concluir e excluir tarefas.

O projeto será desenvolvido incrementalmente, priorizando qualidade de código, testabilidade, documentação e entrega contínua.

## Tecnologias

### Backend
- Java 17
- Spring Boot 4.2.1
- Spring Data JPA
- Maven
- PostgreSQL
- Flyway

### Frontend
- Angular
- TypeScript

### Infraestrutura e DevOps
- Git
- GitHub
- Docker
- Docker Compose
- Nginx

### Testes
- JUnit 5
- Mockito
- AssertJ
- JaCoCo

## Arquitetura

Aplicação monolítica com arquitetura MVC, organizada em camadas de responsabilidade:

- Controller: gerenciamento das requisições HTTP.
- Service: implementação das regras de negócio.
- Repository: acesso e persistência dos dados.
- Entity: representação das entidades persistidas.
- DTO: transferência de dados entre as camadas da aplicação e a API.

## Funcionalidades do MVP

- Cadastro de tarefas.
- Listagem de tarefas.
- Consulta individual.
- Atualização de tarefas.
- Exclusão de tarefas.
- Conclusão e reabertura de tarefas.
- Filtragem por situação.

## Estrutura do projeto

```text
taskflow/
├── backend/
├── frontend/
├── infrastructure/
├── docs/
├── .gitignore
└── README.md
```

## Desenvolvimento

O projeto será desenvolvido incrementalmente, utilizando Git para controle de versão e branches de funcionalidades.

O processo de entrega seguirá as seguintes etapas:

1. Planning
2. Code
3. Build
4. Test
5. Release
6. Deploy
7. Operation
8. Monitoring

## Versionamento

O projeto utiliza Semantic Versioning:

`MAJOR.MINOR.PATCH`

A versão inicial será `0.1.0`.

## Status

Em desenvolvimento — planejamento e estruturação do MVP.

## Licença

A definir.