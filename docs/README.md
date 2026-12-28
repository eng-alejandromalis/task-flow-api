# TaskFlow

### Simple Task Management System

![Version](https://img.shields.io/badge/version-0.1.0-blue?style=flat-square)
![Status](https://img.shields.io/badge/status-in%20development-yellow?style=flat-square)
![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Angular](https://img.shields.io/badge/Angular-DD0031?style=flat-square&logo=angular&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat-square&logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![JUnit_5](https://img.shields.io/badge/JUnit_5-25A162?style=flat-square&logo=junit5&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=flat-square&logo=git&logoColor=white)

Aplicação web para gerenciamento individual de tarefas, desenvolvida com o objetivo de aplicar boas práticas de engenharia de software, desenvolvimento backend, frontend e cultura DevOps.

---

## Objective

Desenvolver uma aplicação simples para cadastrar, consultar, atualizar, concluir e excluir tarefas.

O projeto será desenvolvido incrementalmente, priorizando qualidade de código, testabilidade, documentação e entrega contínua.

## Technologies

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Maven
- PostgreSQL
- Flyway

### Frontend
- Angular
- TypeScript

### Infrastructure & DevOps
- Git
- GitHub
- Docker
- Docker Compose
- Nginx

### Testing
- JUnit 5
- Mockito
- AssertJ
- JaCoCo

## Architecture

Aplicação monolítica com arquitetura MVC, organizada em camadas de responsabilidade:

- **Controller:** gerenciamento das requisições HTTP.
- **Service:** implementação das regras de negócio.
- **Repository:** acesso e persistência dos dados.
- **Entity:** representação das entidades persistidas.
- **DTO:** transferência de dados entre as camadas da aplicação e a API.

## MVP Features

- Cadastro de tarefas.
- Listagem de tarefas.
- Consulta individual.
- Atualização de tarefas.
- Exclusão de tarefas.
- Conclusão e reabertura de tarefas.
- Filtragem por situação.

## Project Structure

```text
taskflow/
├── backend/
├── frontend/
├── infrastructure/
├── docs/
├── .gitignore
└── README.md
```

## Development Workflow

O desenvolvimento seguirá um processo incremental, utilizando Git para controle de versão e branches de funcionalidades.

Etapas do processo de entrega:

1. Planning
2. Code
3. Build
4. Test
5. Release
6. Deploy
7. Operation
8. Monitoring

## Versioning

O projeto utiliza Semantic Versioning:

`MAJOR.MINOR.PATCH`

Versão inicial: `0.1.0`.

## Project Status

**In Development** — planejamento e estruturação do MVP.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE.md) file for details.