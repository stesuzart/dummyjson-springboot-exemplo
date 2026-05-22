# 🌐✨ DummyJSON Spring Boot Exemplo

Projeto exemplo para aulas de **Programação Web II** 💜

A ideia deste projeto é mostrar como uma aplicação **Spring Boot** pode:

✅ criar endpoints REST  
✅ consumir uma API externa  
✅ utilizar `RestTemplate`  
✅ separar Controller, Service, DTO e Model  
✅ retornar JSON automaticamente  
✅ testar endpoints pelo Postman  

---

# 🚀 Tecnologias utilizadas

✨  Java 21
✨  Spring Boot 3
✨  Spring Web
✨  Gradle
✨  Lombok
✨  RestTemplate
✨  DummyJSON API

---

# 🌎 API externa utilizada

```text
https://dummyjson.com
```

---

# 📁 Estrutura do projeto

```text
src/main/java/br/com/aula/dummyjson/
 ├── DummyJsonApplication.java
 ├── config/
 │    └── RestTemplateConfig.java
 │
 ├── controller/
 │    └── ProductController.java
 │
 ├── service/
 │    └── ProductService.java
 │
 ├── dto/
 │    ├── ProductResponse.java
 │    ├── ProductListResponse.java
 │    ├── UserResponse.java
 │    └── AddressResponse.java
 │
 └── model/
      ├── ProductSummary.java
      └── ProductWithUserSummary.java
```

---

# 🔄 Fluxo da aplicação

```text
Postman
   ↓
ProductController
   ↓
ProductService
   ↓
RestTemplate
   ↓
DummyJSON API
   ↓
DTO
   ↓
Model
   ↓
JSON para o Postman
```

---

# ▶️ Como executar

```bash
./gradlew bootRun
```

Windows:

```bash
gradlew.bat bootRun
```

---

# 🧪 Endpoints para testar no Postman

## Listar produtos

```http
GET http://localhost:8080/api/products?limit=5&skip=0
```

## Buscar produto por ID

```http
GET http://localhost:8080/api/products/1
```

## Buscar produto + usuário

```http
GET http://localhost:8080/api/products/1/user/2
```

Esse endpoint consulta duas respostas diferentes da DummyJSON:

- `/products/{productId}`
- `/users/{userId}`

E devolve uma resposta consolidada.

---

# 💜 Observação para os alunos

Os comentários no código foram escritos de forma didática para ajudar no entendimento do fluxo completo da aplicação.

A ideia NÃO é decorar código, mas sim compreender:

✨ como um Controller recebe requisições  
✨ como o Service processa regras  
✨ como o RestTemplate chama APIs externas  
✨ como DTO representa resposta externa  
✨ como Model representa a resposta da nossa aplicação

---

# 👩‍💻 Projeto criado por

**Ste Suzart** ✨  
Projeto educacional para aulas de Programação Web II 💜