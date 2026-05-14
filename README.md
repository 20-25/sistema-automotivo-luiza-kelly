# Sistema Automotivo - Gestão de Estoque de Veículos

Projeto desenvolvido para a UniFECAF como parte prática da atividade de Object Oriented Programming.
Aluna: Luiza Kelly dos Santos.

## Objetivo

Desenvolver uma API REST em Java com Spring Boot para gerenciar o estoque de veículos de uma concessionária. O sistema permite cadastrar, consultar, filtrar, atualizar e remover veículos, marcas e modelos, aplicando conceitos de Programação Orientada a Objetos, persistência de dados e organização em camadas.

## Tecnologias

- Java 17
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA
- Bean Validation
- MySQL 8
- HTML, CSS e JavaScript simples para frontend demonstrativo

## Estrutura principal

- `model`: entidades do sistema (`Marca`, `Modelo`, `Veiculo`)
- `repository`: interfaces de persistência com Spring Data JPA
- `service`: regras de negócio e validações
- `controller`: endpoints REST
- `dto`: objetos de entrada e saída da API
- `exception`: tratamento padronizado de erros
- `db`: scripts SQL de criação e carga inicial
- `frontend`: tela HTML simples para listagem e filtros

## Como executar

1. Crie o banco no MySQL:

```sql
CREATE DATABASE sistema_automotivo CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. Ajuste usuário e senha no arquivo:

```text
src/main/resources/application.properties
```

3. Rode o projeto:

```bash
mvn spring-boot:run
```

4. Acesse a API:

```text
http://localhost:8080/api/veiculos
```

## Endpoints principais

### Marcas

- `GET /api/marcas` - lista marcas
- `POST /api/marcas` - cadastra marca
- `PUT /api/marcas/{id}` - atualiza marca
- `DELETE /api/marcas/{id}` - remove marca

### Modelos

- `GET /api/modelos` - lista modelos
- `POST /api/modelos` - cadastra modelo vinculado a uma marca
- `PUT /api/modelos/{id}` - atualiza modelo
- `DELETE /api/modelos/{id}` - remove modelo

### Veículos

- `GET /api/veiculos` - lista veículos com filtros opcionais
- `GET /api/veiculos/{id}` - busca veículo por ID
- `POST /api/veiculos` - cadastra veículo
- `PUT /api/veiculos/{id}` - atualiza veículo
- `DELETE /api/veiculos/{id}` - remove veículo

## Exemplo de cadastro de veículo

```json
{
  "modeloId": 1,
  "anoFabricacao": 2022,
  "cor": "Prata",
  "preco": 126900.00,
  "quilometragem": 38500,
  "status": "DISPONIVEL",
  "tipo": "SEDAN"
}
```

## Link do GitHub

Após subir este projeto para o GitHub, inserir o link público no PDF e no campo de entrega da atividade.
