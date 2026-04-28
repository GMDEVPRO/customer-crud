# 📋 Sistema de Cadastro de Clientes

API REST completa para gerenciamento de clientes, desenvolvida com **Java 17**, **Spring Boot 3** e **PostgreSQL**.

## 🚀 Tecnologias

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- PostgreSQL
- Lombok
- Maven

## ⚙️ Como rodar o projeto

### Pré-requisitos
- Java 17+
- Maven
- PostgreSQL rodando localmente

### 1. Clone o repositório
```bash
git clone https://github.com/seu-usuario/customer-crud.git
cd customer-crud
```

### 2. Configure o banco de dados
Crie o banco no PostgreSQL:
```sql
CREATE DATABASE customer_db;
```

Edite o arquivo `src/main/resources/application.properties` com suas credenciais:
```properties
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

### 3. Rode a aplicação
```bash
mvn spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

---

## 📡 Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/customers` | Lista todos os clientes |
| GET | `/api/customers/{id}` | Busca cliente por ID |
| GET | `/api/customers/search?name=João` | Busca clientes por nome |
| POST | `/api/customers` | Cadastra novo cliente |
| PUT | `/api/customers/{id}` | Atualiza cliente |
| DELETE | `/api/customers/{id}` | Remove cliente |

---

## 📝 Exemplos de uso

### Cadastrar cliente (POST)
```json
POST /api/customers
Content-Type: application/json

{
  "name": "João Silva",
  "email": "joao@email.com",
  "phone": "(11) 99999-9999",
  "cpf": "123.456.789-00",
  "address": "Rua das Flores, 123 - São Paulo/SP"
}
```

### Resposta de sucesso (201 Created)
```json
{
  "id": 1,
  "name": "João Silva",
  "email": "joao@email.com",
  "phone": "(11) 99999-9999",
  "cpf": "123.456.789-00",
  "address": "Rua das Flores, 123 - São Paulo/SP",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

### Atualizar cliente (PUT)
```json
PUT /api/customers/1
Content-Type: application/json

{
  "name": "João Silva Atualizado",
  "email": "joao.novo@email.com",
  "phone": "(11) 88888-8888",
  "cpf": "123.456.789-00"
}
```

---

## 🛡️ Validações

- **Nome**: obrigatório, entre 2 e 100 caracteres
- **E-mail**: obrigatório, formato válido e único
- **Telefone**: obrigatório
- **CPF**: obrigatório e único

---

## 👨‍💻 Autor

Desenvolvido por **[Seu Nome]**  
🔗 [LinkedIn](https://linkedin.com/in/seu-perfil) | [GitHub](https://github.com/seu-usuario)
