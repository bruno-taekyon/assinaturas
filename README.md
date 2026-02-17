# Sistema de Assinaturas - Streaming Service

## 📝 Visão Geral
Este projeto é um sistema de gestão de assinaturas para um serviço de streaming.  
Permite que usuários criem, consultem e cancelem assinaturas, com renovação automática, controle de tentativas de pagamento e distinção de perfis de usuários (normal e admin).

O sistema foi desenvolvido com **Spring Boot** e utiliza banco de dados, cache e filas para garantir performance, escalabilidade e confiabilidade.

---

## 🚀 Tecnologias Utilizadas

| Tecnologia | Uso |
|------------|-----|
| **Java 17** | Linguagem principal |
| **Spring Boot 4.x** | Framework principal |
| **Spring Data JPA** | Persistência com PostgreSQL |
| **PostgreSQL** | Banco relacional |
| **Spring Data Redis** | Cache de assinaturas para reduzir queries ao banco |
| **Spring Security + JWT** | Autenticação e autorização, perfis `ROLE` e `ADMIN` |
| **SpringDoc OpenAPI** | Documentação e teste de APIs (Swagger UI) |
| **Spring Boot Logging (SLF4J + Logback)** | Logs estruturados em todas as camadas |
| **RabbitMQ** | Processamento assíncrono de eventos, ex: cobrança de assinatura |
| **Docker + Docker Compose** | Orquestração dos serviços: app, PostgreSQL, Redis e RabbitMQ |
| **JUnit + Mockito** | Testes unitários e mocks

Manter o docker-compose executando:
docker-compose up

Rodar o projeto:
mvn spring-boot:run

Swagger:
http://localhost:8080/swagger-ui.html

Rabbit:
http://localhost:15672
user: guest
pass: guest
