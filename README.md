# 🎬 Projeto Cinema - JDBC

Sistema de gerenciamento de cinema desenvolvido em Java utilizando JDBC para conexão com banco de dados MySQL.

O projeto implementa operações CRUD para gerenciamento de informações do cinema, aplicando conceitos de Programação Orientada a Objetos e persistência de dados utilizando SQL.

---

## 📖 Objetivo

Este projeto foi desenvolvido com o objetivo de praticar:

- Programação Orientada a Objetos (POO)
- JDBC
- SQL
- MySQL
- Arquitetura em camadas
- Tratamento de exceções
- Organização de projetos Java

---

## 🚀 Tecnologias utilizadas

- Java
- JDBC
- MySQL
- Maven
- SQL
- Git

---

## 📂 Estrutura do projeto

```
src
├── model
├── dao
├── connection
├── service
├── util
└── main
```

---

## 🗄️ Banco de Dados

O projeto utiliza MySQL.

Exemplo de configuração da conexão:

```java
private static final String URL = "jdbc:mysql://localhost:3306/cinema";
private static final String USER = "root";
private static final String PASSWORD = "senha";
```

---

## ⚙️ Como executar

### Pré-requisitos

- Java 17+
- Maven
- MySQL
