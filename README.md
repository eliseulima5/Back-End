# 🏎️ Need For Speed - API REST

Este projeto é uma API REST desenvolvida em **Spring Boot** para gerenciar pilotos de corrida.  
Permite criar, listar, buscar, atualizar e deletar pilotos no sistema.  

---

## 🚀 Tecnologias Utilizadas
- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- Jakarta Validation
- Banco de Dados Relacional (H2/MySQL/PostgreSQL)
- Maven

---

## 📂 Estrutura do Projeto
- **model** → contém a entidade `Driver`
- **repository** → interface `DriverRepository` para acesso ao banco
- **service** → classe `DriverService` com a lógica de negócio
- **controller** → classe `DriverController` com os endpoints REST
- **NeedForSpeedApplication** → classe principal para rodar o projeto

---

## 🔗 Endpoints Disponíveis
- `GET /api/drivers` → Lista todos os pilotos
- `GET /api/drivers/{id}` → Busca piloto por ID
- `POST /api/drivers` → Cria um novo piloto
- `PUT /api/drivers/{id}` → Atualiza os dados de um piloto
- `DELETE /api/drivers/{id}` → Remove um piloto

---

## 📌 Exemplo de JSON para Criar um Piloto
```json
{
  "name": "Lewis Hamilton",
  "team": "Mercedes",
  "age": 39
}
```
▶️ Como Rodar o Projeto

Clone o repositório:

git clone https://github.com/seu-usuario/need-for-speed.git


Entre na pasta do projeto:

cd need-for-speed


Execute o projeto com Maven ou sua IDE:

mvn spring-boot:run


Acesse a API em:

http://localhost:8080/api/drivers


