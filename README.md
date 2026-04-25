
# Checkpoint 5 - Auto Escola 3ESPA

## Disciplina
SOA e WebServices

## Professor
Carlos Eduardo Machado de Oliveira

## Integrantes
- MATHEUS FARIAS DE LIMA - RM554254
- MIGUEL MAURICIO PARRADO PATARROYO - RM554007
- VITOR PINHEIRO NASCIMENTO - RM553693
- GABRIEL LEÃO - RM552642
- PEDRO HENRIQUE NARDACI CHAVES - RM553988

## Descrição do Projeto
Este projeto consiste no desenvolvimento de uma API ReST com Spring Boot para gerenciamento de uma auto-escola, com foco no agendamento de instruções, controle de alunos e instrutores, autenticação com JWT e integração com serviço externo de consulta de CEP.

A aplicação foi construída para atender aos requisitos da Checkpoint 5, evoluindo a API já existente com recursos de cancelamento de instruções, consumo de API externa, documentação automática com Swagger e configuração de CORS.

## Tecnologias Utilizadas
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- Flyway
- MySQL
- Swagger / SpringDoc OpenAPI
- Maven

O projeto utiliza Spring Boot 3.5.6, Java 21 no `pom.xml`, Spring Security com JWT, SpringDoc para documentação, Flyway para versionamento do banco e configuração de CORS dedicada. 

## Funcionalidades
- Autenticação de usuários com JWT
- CRUD de alunos
- CRUD de instrutores
- Agendamento de instruções
- Cancelamento de instruções
- Consulta de endereço por CEP via API externa
- Health-check da aplicação
- Documentação automática com Swagger
- Controle de acesso com rotas protegidas
- Versionamento do banco de dados com Flyway

Essas funcionalidades aparecem na estrutura do projeto por meio dos controllers de alunos, instrutores, autenticação, instruções, endereço e health-check, além dos casos de uso de agendamento e cancelamento, configuração de Swagger, CORS e segurança.

## Regras de Negócio Implementadas
- O aluno deve estar ativo para agendar instruções
- O instrutor deve estar ativo para agendar instruções
- O instrutor não pode possuir duas instruções no mesmo horário
- O aluno não pode possuir mais de duas instruções no mesmo dia
- O agendamento deve respeitar a antecedência mínima
- O agendamento deve respeitar o horário de funcionamento da auto-escola
- O cancelamento de instruções considera regras de negócio específicas

As validações de agendamento e cancelamento estão organizadas em validadores dedicados e em casos de uso específicos dentro da aplicação. 

## Estrutura de Endpoints
### Públicos
- `POST /login`
- `GET /enderecos/{cep}`
- `GET /health-check`
- `GET /swagger-ui.html`
- `GET /swagger-ui/index.html`

### Protegidos
- `POST /alunos`
- `GET /alunos`
- `GET /alunos/{id}`
- `PUT /alunos`
- `DELETE /alunos/{id}`

- `POST /instrutores`
- `GET /instrutores`
- `GET /instrutores/{id}`
- `PUT /instrutores`
- `DELETE /instrutores/{id}`

- `POST /instrucoes`
- `DELETE /instrucoes/{id}`

## Como Executar o Projeto
### Pré-requisitos
- JDK 21
- Maven
- MySQL

### Passos
1. Clone este repositório:
   ```bash
   git clone <URL_DO_REPOSITORIO>


2. Acesse a pasta do projeto:

   ```bash
   cd Auto_Escola_3ESPA
   ```

3. Configure o banco de dados MySQL conforme as propriedades da aplicação.

4. Execute as migrations automaticamente com o Flyway ao iniciar a aplicação.

5. Rode o projeto com Maven Wrapper:

   ```bash
   ./mvnw spring-boot:run
   ```

   No Windows:

   ```bash
   mvnw.cmd spring-boot:run
   ```

6. A aplicação será iniciada em:

   ```text
   http://localhost:8080
   ```

O projeto possui `application.properties` com datasource MySQL, migrations em `src/main/resources/db/migration` e Maven Wrapper versionado no repositório.

## Autenticação

A autenticação é feita via JWT.

Para obter um token, envie uma requisição para:

```http
POST /login
```

Exemplo de body:

```json
{
  "login": "admin",
  "senha": "admin123"
}
```

Após obter o token, envie-o no header:

```http
Authorization: Bearer SEU_TOKEN
```

A configuração de segurança usa filtro JWT, rotas públicas específicas e controle stateless com Spring Security.

## Documentação Swagger

Após iniciar a aplicação, a documentação poderá ser acessada em:

```text
http://localhost:8080/swagger-ui/index.html
```

A documentação OpenAPI foi configurada com esquema Bearer Token JWT.

## Integração Externa

A API possui integração com o serviço ViaCEP para consulta de endereços a partir do CEP informado.

Endpoint:

```http
GET /enderecos/{cep}
```

## Banco de Dados

O banco é versionado com Flyway e contém migrations para:

* criação de instrutores
* criação de usuários
* criação de alunos
* criação de instruções
* alterações estruturais necessárias para evolução da API

## Organização do Projeto

A estrutura do projeto segue separação por camadas, incluindo:

* `adapter.in.controller`
* `adapter.out.repository.persistence`
* `application.core.domain`
* `application.core.service`
* `application.core.usecase`
* `application.core.validation`
* `config`
* `exception`

## Objetivo Acadêmico

Este projeto foi desenvolvido como entrega da Checkpoint 5 da disciplina de SOA e WebServices, com foco em boas práticas no desenvolvimento de APIs REST com Spring Boot, autenticação segura, integração com serviços externos e organização em camadas.


