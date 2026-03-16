# 📝 Todo API

API REST para gerenciamento de tarefas (Todos), desenvolvida com **Java** e **Spring Boot**.

## 🚀 Tecnologias utilizadas

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Swagger / OpenAPI

---

# 📌 Funcionalidades

* Criar uma tarefa
* Listar todas as tarefas
* Buscar tarefa por ID
* Atualizar tarefa
* Deletar tarefa

---

# ⚙️ Como rodar o projeto

### 1️⃣ Clonar o repositório

```bash
git clone https://github.com/seu-usuario/todo-api.git
```

### 2️⃣ Entrar na pasta do projeto

```bash
cd todo-api
```

### 3️⃣ Configurar o banco de dados

Criar o banco no MySQL:

```sql
CREATE DATABASE todo_db;
```

Configurar no `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todo_db
spring.datasource.username=root
spring.datasource.password=sua_senha

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4️⃣ Rodar a aplicação

No terminal:

```bash
mvn spring-boot:run
```

Ou rodar a classe `Application` pela IDE.

---

# 📚 Documentação da API

A documentação está disponível através do **Swagger**.

Após iniciar o projeto, acesse:

```
http://localhost:8080/swagger-ui/index.html
```

---

# 📬 Exemplos de requisição

### Criar Todo

POST `/todos`

```json
{
  "nome": "Estudar Spring Boot",
  "descricao": "Criar primeira API",
  "prioridade": 1,
  "realizado": false
}
```

---

### Listar Todos

GET `/todos`

---

### Atualizar Todo

PUT `/todos/{id}`

---

### Deletar Todo

DELETE `/todos/{id}`

---

# 📂 Estrutura do projeto

```
src
 └── main
      └── java
           └── controller
           └── service
           └── repository
           └── model
```

---

# 👨‍💻 Autor

Desenvolvido por **Ianca Placimo**
