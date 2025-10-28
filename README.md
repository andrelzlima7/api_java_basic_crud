# 🛒 Api Java Basic Crud

Uma API simples em **Java puro** com **PostgreSQL**, criada para estudos.  
Permite gerenciar uma **lista de compras de supermercado** com operações CRUD completas.

---

## 🚀 Tecnologias usadas

- Java 17
- Servidor HTTP nativo (`com.sun.net.httpserver.HttpServer`)
- PostgreSQL
- JDBC
- Gson (para JSON)

---


## 🗃️ Banco de Dados

### Criar banco e tabela

```sql
CREATE DATABASE api_crud_basic_crud;

\c api_crud_basic_crud

CREATE TABLE items (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    quantity INTEGER NOT NULL,
    bought BOOLEAN DEFAULT FALSE
);
```
---
## ⚙️ Configuração
- Atualize a classe ConnectionDataBase.java com suas credenciais:
``` JAVA
package br.com.basiccrud.database;

private static final String URL = "jdbc:postgresql://localhost:5432/shopping_list";
private static final String USER = "postgres";
private static final String PASSWORD = "sua_senha";
``` 
- Adicione as dependências ao pom.xml:
```xml
<dependency>
  <groupId>org.postgresql</groupId>
  <artifactId>postgresql</artifactId>
  <version>42.7.3</version>
</dependency>
<dependency>
  <groupId>com.google.code.gson</groupId>
  <artifactId>gson</artifactId>
  <version>2.10.1</version>
</dependency>
```
---
## 📮 Endpoints
- GET http://localhost:8080/api_java_basic_crud
```bash

// Response
[
  { "id": 1, "name": "Leite", "quantity": 2, "bought": false },
  { "id": 2, "name": "Arroz 5kg", "quantity": 1, "bought": true }
]
```
- POST http://localhost:8080/api_java_basic_crud
```bash

// POST
{
  "name": "Feijão",
  "quantity": 3,
  "bought": false
}

// RESPONSE
Item criado com sucesso!
```

- PUT http://localhost:8080/api_java_basic_crud
```bash

// PUT
{
  "id": 2,
  "name": "Arroz Branco 5kg",
  "quantity": 2,
  "bought": true
}

// RESPONSE
Item atualizado com sucesso!
```

- DELETE http://localhost:8080/api_java_basic_crud?id={id}
```bash

// DELETE
DELETE http://localhost:8080/api_java_basic_crud?id=3


// RESPONSE
Item removido com sucesso!
```
---
## 🧪 Testes de API

Você pode testar usando:

- Bruno (open source)
- Hoppscotch
- IntelliJ HTTP Client (api-test.http)
- Postman / Insomnia

## 🧠 Autor

### André Luiz de Lima
- 📍 Projeto criado para estudos de Java e APIs RESTful.

Sinta-se à vontade para clonar, estudar, modificar ou expandir a aplicação de acordo com suas necessidades.

---

### 📬 Contato

Se tiver dúvidas ou sugestões, entre em contato:

- **E-mail:** andrelzlima7@gmail.com
- **LinkedIn:** [André Luiz de Lima](https://www.linkedin.com/in/andr%C3%A9-luiz-de-lima-66958319b/)

Obrigado por conferir a documentação! 🚀
