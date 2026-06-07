# DefenseShield Orbital Intelligence

**Global Solution 2026.1 - SOA**  
**Tema:** Space Connect - Tecnologia Espacial aplicada a desafios reais  
**Slogan:** Transformando dados espaciais em inteligência para proteger o futuro.

---

## Integrantes

| Integrante | RM |
|---|---:|
| Lorenzo Hayashi Mangini | 554901 |
| Victorio Bastelli | 5554723 |
| Vitor Bebiano | 555026 |
| Milton Cezar Bacanieski | 555206 |

---

## 1. Descrição da Solução Proposta

O **DefenseShield Orbital Intelligence** é uma plataforma de monitoramento, análise e gestão de alertas de risco baseada em conceitos da indústria espacial, sensoriamento remoto, dados satelitais, sensores IoT, APIs externas e sistemas autônomos.

A aplicação foi construída para demonstrar uma arquitetura orientada a serviços, utilizando uma **API REST** para gestão dos alertas, um **Web Service SOAP** para processamento e análise de risco, persistência com **H2 Database**, documentação interativa com **Swagger/OpenAPI** e integração com serviço externo de clima por meio da API pública **Open-Meteo**.

A solução simula o recebimento, cadastro, análise e processamento de alertas relacionados a:

- Queimadas;
- Enchentes;
- Desmatamento;
- Falhas em infraestrutura crítica;
- Movimentações suspeitas.

O projeto foi desenvolvido em **Java 21** com **Spring Boot**, seguindo uma arquitetura hexagonal simples, também conhecida como **Ports and Adapters**, para separar regras de negócio, casos de uso, interfaces de entrada, persistência, SOAP e integrações externas.

---

## 2. Problema Resolvido

Governos, empresas de infraestrutura, operadores logísticos, organizações ambientais e equipes de defesa civil precisam acompanhar grandes volumes de dados provenientes de satélites, sensores, drones, sistemas climáticos e fontes externas.

Esse volume de informação dificulta a identificação rápida de eventos críticos, como queimadas, enchentes, desmatamento, falhas operacionais e movimentações suspeitas em áreas estratégicas. A demora na análise pode aumentar impactos ambientais, econômicos, sociais e operacionais.

O DefenseShield Orbital Intelligence propõe uma solução de software orientada a serviços para centralizar alertas, classificar sua severidade, consultar dados externos e gerar recomendações de resposta a partir de regras de análise reutilizáveis.

---

## 3. Objetivos da Aplicação

### Objetivo Geral

Desenvolver uma aplicação backend capaz de demonstrar comunicação entre serviços distribuídos, combinando API REST, Web Service SOAP, persistência de dados, integração externa e princípios de Programação Orientada a Objetos no contexto Space Connect.

### Objetivos Específicos

- Cadastrar, consultar, atualizar e remover alertas de risco;
- Classificar alertas por tipo, severidade e status;
- Processar alertas por meio de um Web Service SOAP;
- Demonstrar integração entre API REST e SOAP;
- Persistir os dados em banco H2;
- Validar entradas de dados com Bean Validation;
- Tratar erros de forma padronizada;
- Expor documentação interativa via Swagger;
- Demonstrar consumo de serviço externo REST com Open-Meteo;
- Aplicar abstração, encapsulamento, herança e polimorfismo;
- Fornecer evidências de funcionamento por meio de prints e testes automatizados.

---

## 4. Arquitetura da Solução

A aplicação segue uma arquitetura hexagonal simples, com separação clara entre domínio, aplicação, infraestrutura e apresentação.

```text
br.com.fiap.defenseshield
├── application
│   ├── dto
│   ├── port
│   │   ├── in
│   │   └── out
│   └── service
├── domain
│   ├── enums
│   ├── exception
│   └── model
├── infrastructure
│   ├── config
│   ├── external
│   │   └── weather
│   ├── persistence
│   │   ├── adapter
│   │   ├── entity
│   │   ├── mapper
│   │   └── repository
│   └── soap
│       ├── client
│       ├── config
│       └── endpoint
└── presentation
    ├── exception
    └── rest
```

### Camadas

| Camada | Responsabilidade |
|---|---|
| Domain | Contém os modelos principais, enums, exceções e regras de negócio independentes de framework. |
| Application | Contém os casos de uso, DTOs e portas de entrada e saída. |
| Infrastructure | Contém adapters de banco, repositórios JPA, configuração SOAP, cliente SOAP interno e cliente externo Open-Meteo. |
| Presentation | Contém controllers REST, documentação OpenAPI e tratamento HTTP de erros. |

### Princípios SOA Aplicados

| Princípio | Aplicação no projeto |
|---|---|
| Baixo acoplamento | REST, SOAP, persistência e domínio são separados por interfaces e adapters. |
| Reutilização de serviços | O serviço SOAP de análise de risco pode ser consumido por REST ou por ferramentas externas. |
| Interoperabilidade | A API REST usa JSON e o Web Service SOAP usa XML/WSDL. |
| Contrato de serviço | O REST é documentado via OpenAPI/Swagger e o SOAP via XSD/WSDL. |
| Integração entre sistemas | O endpoint REST `/api/risk-alerts/{id}/process-soap` consome o serviço SOAP interno. |
| Separação de responsabilidades | Controllers, serviços, domínio, repositórios e clients possuem responsabilidades distintas. |

---

## 5. Diagrama de Arquitetura SOA

O diagrama abaixo representa a comunicação entre os consumidores, a API REST, o Web Service SOAP, o banco de dados H2 e a integração externa Open-Meteo.

<img src="docs/diagrams/defenseshield-architecture.png" alt="Diagrama de Arquitetura SOA do DefenseShield Orbital Intelligence" width="100%">

---

## 6. Entidade Principal do Domínio

A entidade principal da aplicação é `RiskAlert`, responsável por representar um alerta de risco identificado a partir de fontes como satélites, sensores IoT, drones, sistemas climáticos ou operadores externos.

### Campos

| Campo | Tipo | Descrição |
|---|---|---|
| `id` | `Long` | Identificador único do alerta. |
| `title` | `String` | Título resumido do alerta. |
| `description` | `String` | Descrição detalhada do evento. |
| `riskType` | `RiskType` | Tipo de risco monitorado. |
| `severity` | `Severity` | Severidade do alerta. |
| `latitude` | `Double` | Latitude do evento. |
| `longitude` | `Double` | Longitude do evento. |
| `source` | `String` | Origem do alerta. |
| `status` | `AlertStatus` | Status operacional do alerta. |
| `detectedAt` | `LocalDateTime` | Data e hora da detecção. |
| `createdAt` | `LocalDateTime` | Data e hora de criação do registro. |
| `updatedAt` | `LocalDateTime` | Data e hora da última atualização. |

### Enums

```java
RiskType: FIRE, FLOOD, DEFORESTATION, INFRASTRUCTURE_FAILURE, SUSPICIOUS_MOVEMENT
Severity: LOW, MEDIUM, HIGH, CRITICAL
AlertStatus: OPEN, IN_ANALYSIS, RESOLVED
```

---

## 7. Programação Orientada a Objetos

O projeto aplica os quatro pilares de Programação Orientada a Objetos de forma objetiva.

| Pilar | Implementação |
|---|---|
| Abstração | Interfaces de ports e casos de uso, como serviços de entrada e saída. |
| Encapsulamento | Atributos privados nas entidades, DTOs e modelos, com acesso controlado. |
| Herança | Classe base para campos comuns como `id`, `createdAt` e `updatedAt`. |
| Polimorfismo | Estratégias de recomendação por severidade implementando uma interface comum. |

### Estratégias de Recomendação

A geração de recomendação segue o padrão Strategy, variando conforme a severidade do alerta.

| Classe | Severidade | Score | Prioridade | Recomendação |
|---|---|---:|---|---|
| `LowRiskRecommendationStrategy` | `LOW` | 25 | `NORMAL` | Monitoramento periódico recomendado. |
| `MediumRiskRecommendationStrategy` | `MEDIUM` | 50 | `ATTENTION` | Acompanhar evolução do evento e manter equipe em alerta. |
| `HighRiskRecommendationStrategy` | `HIGH` | 75 | `URGENT` | Acionar equipe técnica e intensificar monitoramento por satélite. |
| `CriticalRiskRecommendationStrategy` | `CRITICAL` | 100 | `EMERGENCY` | Acionar resposta imediata, monitoramento contínuo e comunicação com autoridades responsáveis. |

---

## 8. API REST

A API REST expõe os recursos principais da aplicação em JSON. A documentação interativa fica disponível via Swagger.

### Swagger

```text
http://localhost:8080/swagger-ui/index.html
```

### OpenAPI JSON

```text
http://localhost:8080/v3/api-docs
```

### Endpoints REST

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/api/risk-alerts` | Lista todos os alertas. |
| `GET` | `/api/risk-alerts/{id}` | Busca um alerta por ID. |
| `POST` | `/api/risk-alerts` | Cria um novo alerta. |
| `PUT` | `/api/risk-alerts/{id}` | Atualiza um alerta existente. |
| `DELETE` | `/api/risk-alerts/{id}` | Remove um alerta. |
| `GET` | `/api/risk-alerts/severity/{severity}` | Lista alertas por severidade. |
| `GET` | `/api/risk-alerts/status/{status}` | Lista alertas por status. |
| `PATCH` | `/api/risk-alerts/{id}/resolve` | Marca um alerta como resolvido. |
| `POST` | `/api/risk-alerts/{id}/process-soap` | Processa o alerta via SOAP e retorna a recomendação. |
| `GET` | `/api/weather-risk?latitude={lat}&longitude={lon}` | Consulta dados climáticos externos na Open-Meteo. |

### Validações REST

| Campo | Regra |
|---|---|
| `title` | Obrigatório, mínimo de 3 caracteres. |
| `description` | Obrigatório. |
| `riskType` | Obrigatório. |
| `severity` | Obrigatório. |
| `latitude` | Obrigatória, entre -90 e 90. |
| `longitude` | Obrigatória, entre -180 e 180. |
| `source` | Obrigatório. |
| `detectedAt` | Obrigatório. |

### Exemplo de Request - Criar Alerta

```json
{
  "title": "Satellite fire detection in Amazon region",
  "description": "High temperature anomaly detected by orbital monitoring system.",
  "riskType": "FIRE",
  "severity": "HIGH",
  "latitude": -3.4653,
  "longitude": -62.2159,
  "source": "Orbital Sensor Network",
  "detectedAt": "2026-06-07T18:30:00"
}
```

### Exemplo de Response - Alerta Criado

```json
{
  "id": 4,
  "title": "Satellite fire detection in Amazon region",
  "description": "High temperature anomaly detected by orbital monitoring system.",
  "riskType": "FIRE",
  "severity": "HIGH",
  "latitude": -3.4653,
  "longitude": -62.2159,
  "source": "Orbital Sensor Network",
  "status": "OPEN",
  "detectedAt": "2026-06-07T18:30:00",
  "createdAt": "2026-06-07T18:31:10",
  "updatedAt": "2026-06-07T18:31:10"
}
```

### Exemplo de Response - Erro de Validação

```json
{
  "status": 400,
  "error": "Validation failed",
  "message": "Invalid request fields",
  "path": "/api/risk-alerts",
  "fieldErrors": {
    "title": "Title must have at least 3 characters",
    "latitude": "Latitude must be greater than or equal to -90",
    "detectedAt": "Detected date and time is required"
  }
}
```

---

## 9. Web Service SOAP

O projeto também disponibiliza um Web Service SOAP usando Spring Web Services. O contrato é definido por XSD e exposto como WSDL.

### WSDL

```text
http://localhost:8080/ws/risk-alerts.wsdl
```

A URL deve ser acessada via **HTTP**, não HTTPS.

### Namespace SOAP

```text
http://fiap.com.br/defenseshield/soap
```

### Operações SOAP

| Operação | Tipo | Descrição |
|---|---|---|
| `getRiskAnalysis` | Consulta | Recebe `alertId`, `riskType` e `severity`, retornando score, recomendação e prioridade. |
| `processRiskAlert` | Processamento | Recebe dados de um alerta e retorna análise de risco processada. |

### Regras de Análise SOAP

| Severidade | Risk Score | Priority Level | Recommendation |
|---|---:|---|---|
| `LOW` | 25 | `NORMAL` | Monitoramento periódico recomendado. |
| `MEDIUM` | 50 | `ATTENTION` | Acompanhar evolução do evento e manter equipe em alerta. |
| `HIGH` | 75 | `URGENT` | Acionar equipe técnica e intensificar monitoramento por satélite. |
| `CRITICAL` | 100 | `EMERGENCY` | Acionar resposta imediata, monitoramento contínuo e comunicação com autoridades responsáveis. |

### Exemplo SOAP - getRiskAnalysis Request

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:soap="http://fiap.com.br/defenseshield/soap">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:getRiskAnalysisRequest>
         <soap:alertId>1</soap:alertId>
         <soap:riskType>FIRE</soap:riskType>
         <soap:severity>CRITICAL</soap:severity>
      </soap:getRiskAnalysisRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### Exemplo SOAP - getRiskAnalysis Response

```xml
<SOAP-ENV:Envelope xmlns:SOAP-ENV="http://schemas.xmlsoap.org/soap/envelope/">
   <SOAP-ENV:Header/>
   <SOAP-ENV:Body>
      <ns2:getRiskAnalysisResponse xmlns:ns2="http://fiap.com.br/defenseshield/soap">
         <ns2:alertId>1</ns2:alertId>
         <ns2:riskScore>100</ns2:riskScore>
         <ns2:recommendation>Acionar resposta imediata, monitoramento contínuo e comunicação com autoridades responsáveis.</ns2:recommendation>
         <ns2:priorityLevel>EMERGENCY</ns2:priorityLevel>
      </ns2:getRiskAnalysisResponse>
   </SOAP-ENV:Body>
</SOAP-ENV:Envelope>
```

### Exemplo SOAP - processRiskAlert Request

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:soap="http://fiap.com.br/defenseshield/soap">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:processRiskAlertRequest>
         <soap:title>Critical flood detected by orbital radar</soap:title>
         <soap:riskType>FLOOD</soap:riskType>
         <soap:severity>HIGH</soap:severity>
         <soap:latitude>-23.5505</soap:latitude>
         <soap:longitude>-46.6333</soap:longitude>
      </soap:processRiskAlertRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### Exemplo SOAP - processRiskAlert Response

```xml
<SOAP-ENV:Envelope xmlns:SOAP-ENV="http://schemas.xmlsoap.org/soap/envelope/">
   <SOAP-ENV:Header/>
   <SOAP-ENV:Body>
      <ns2:processRiskAlertResponse xmlns:ns2="http://fiap.com.br/defenseshield/soap">
         <ns2:riskScore>75</ns2:riskScore>
         <ns2:recommendation>Acionar equipe técnica e intensificar monitoramento por satélite.</ns2:recommendation>
         <ns2:priorityLevel>URGENT</ns2:priorityLevel>
         <ns2:processedAt>2026-06-07T18:56:00</ns2:processedAt>
      </ns2:processRiskAlertResponse>
   </SOAP-ENV:Body>
</SOAP-ENV:Envelope>
```

---

## 10. Integração entre REST e SOAP

A integração principal ocorre no endpoint REST:

```text
POST /api/risk-alerts/{id}/process-soap
```

### Fluxo de Processamento

1. O cliente envia uma requisição REST informando o ID do alerta.
2. A API REST consulta o alerta persistido no H2.
3. A camada de aplicação aciona a porta de análise de risco.
4. O adapter SOAP interno consome o serviço SOAP da própria aplicação.
5. O serviço SOAP calcula `riskScore`, `recommendation` e `priorityLevel` com base na severidade.
6. A API REST consolida os dados do alerta com o resultado SOAP.
7. O cliente recebe uma resposta JSON com os dados do alerta e a recomendação processada.

### Exemplo de Response REST com Resultado SOAP

```json
{
  "alert": {
    "id": 1,
    "title": "Critical fire detected by satellite",
    "riskType": "FIRE",
    "severity": "CRITICAL",
    "status": "OPEN"
  },
  "riskScore": 100,
  "recommendation": "Acionar resposta imediata, monitoramento contínuo e comunicação com autoridades responsáveis.",
  "priorityLevel": "EMERGENCY",
  "processedAt": "2026-06-07T18:42:40"
}
```

Essa integração demonstra interoperabilidade entre JSON/HTTP e XML/SOAP, mantendo cada serviço com responsabilidades próprias e contrato definido.

---

## 11. Integração Externa Open-Meteo

A aplicação possui um endpoint REST adicional para consultar dados meteorológicos simples por latitude e longitude.

```text
GET /api/weather-risk?latitude=-23.5505&longitude=-46.6333
```

O endpoint consome a API pública:

```text
https://api.open-meteo.com/v1/forecast
```

A integração não exige chave de API. Em caso de indisponibilidade do serviço externo, a aplicação retorna uma mensagem amigável, sem interromper o fluxo principal de cadastro e processamento dos alertas.

---

## 12. Persistência de Dados

A persistência é feita com Spring Data JPA e H2 Database em memória.

### H2 Console

```text
http://localhost:8080/h2-console
```

### Configuração de Conexão

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:defenseshield` |
| User Name | `sa` |
| Password | vazio |

### Configurações principais

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:defenseshield
  h2:
    console:
      enabled: true
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

O arquivo `data.sql` carrega alertas iniciais para facilitar a demonstração do sistema.

---

## 13. Tecnologias Utilizadas

| Tecnologia | Uso no projeto |
|---|---|
| Java 21 | Linguagem principal da aplicação. |
| Spring Boot | Framework base para configuração e execução. |
| Spring Web | Construção da API REST. |
| Spring Data JPA | Persistência dos alertas. |
| H2 Database | Banco de dados em memória para demonstração. |
| Bean Validation | Validação dos DTOs de entrada. |
| Spring Web Services | Implementação do Web Service SOAP. |
| WSDL/XSD | Contrato do serviço SOAP. |
| Swagger/OpenAPI | Documentação interativa da API REST. |
| Maven | Gerenciamento de dependências e build. |
| JUnit 5 | Testes automatizados. |
| Mockito | Testes unitários com mocks. |
| Open-Meteo API | Integração externa REST de dados climáticos. |
| Lombok | Redução de código repetitivo em modelos e DTOs. |

---

## 14. Como Rodar o Projeto

### Pré-requisitos

- Java 21 instalado;
- Maven configurado ou uso do Maven Wrapper;
- Porta `8080` disponível.

### Executar a Aplicação

```bash
./mvnw spring-boot:run
```

Ou, caso o Maven esteja instalado globalmente:

```bash
mvn spring-boot:run
```

### Executar os Testes

```bash
./mvnw test
```

### Gerar o Build

```bash
./mvnw clean package
```

---

## 15. Como Testar a Aplicação

### Teste via Swagger

1. Iniciar a aplicação com `./mvnw spring-boot:run`.
2. Acessar `http://localhost:8080/swagger-ui/index.html`.
3. Abrir o grupo `Risk Alert API`.
4. Executar `GET /api/risk-alerts` para listar os dados iniciais.
5. Executar `POST /api/risk-alerts` com um JSON válido.
6. Executar `PUT /api/risk-alerts/{id}` para atualizar um alerta.
7. Executar `PATCH /api/risk-alerts/{id}/resolve` para marcar um alerta como resolvido.
8. Executar `POST /api/risk-alerts/{id}/process-soap` para validar a integração REST para SOAP.
9. Executar `DELETE /api/risk-alerts/{id}` para remover um alerta.
10. Executar um `POST /api/risk-alerts` inválido para validar o tratamento de erro.

### Teste via Postman

1. Criar uma collection chamada `DefenseShield Orbital Intelligence`.
2. Cadastrar as requisições REST listadas na seção de endpoints.
3. Usar `Content-Type: application/json` para `POST` e `PUT`.
4. Executar primeiro o `GET /api/risk-alerts` para identificar IDs existentes.
5. Criar um novo alerta com `POST /api/risk-alerts`.
6. Atualizar o alerta criado com `PUT /api/risk-alerts/{id}`.
7. Processar o alerta com `POST /api/risk-alerts/{id}/process-soap`.
8. Resolver o alerta com `PATCH /api/risk-alerts/{id}/resolve`.
9. Remover o alerta com `DELETE /api/risk-alerts/{id}`.

### Teste SOAP via Ferramenta HTTP

O serviço SOAP pode ser validado com SoapUI, IntelliJ HTTP Client, Postman ou qualquer ferramenta que envie XML por HTTP.

- Endpoint SOAP: `http://localhost:8080/ws`
- WSDL: `http://localhost:8080/ws/risk-alerts.wsdl`
- Header: `Content-Type: text/xml`
- Método HTTP: `POST`

---

## 16. Testes Automatizados

A aplicação possui testes automatizados para validar os principais pontos técnicos.

| Teste | Objetivo |
|---|---|
| Teste unitário do service | Validar criação de alerta e fluxo de caso de uso. |
| Teste de estratégia de recomendação | Validar score, prioridade e recomendação por severidade. |
| Teste do controller REST com MockMvc | Validar contrato HTTP dos endpoints REST. |
| Teste do serviço de análise SOAP | Validar a regra de geração da análise de risco. |

Resultado validado:

```text
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## 17. Evidências de Funcionamento

As evidências abaixo documentam a aplicação em execução, a API REST, a integração REST para SOAP, a persistência H2, o WSDL, as chamadas SOAP e os testes automatizados.

### Evidência 01 - Aplicação iniciada com sucesso

<img src="prints/Screenshot%20From%202026-06-07%2018-34-29.png" alt="Aplicação Spring Boot iniciada com sucesso na porta 8080" width="100%">

### Evidência 02 - Swagger UI com endpoints REST disponíveis

<img src="prints/Screenshot%20From%202026-06-07%2018-34-44.png" alt="Swagger UI exibindo os endpoints REST da aplicação" width="100%">

### Evidência 03 - REST GET listar alertas

<img src="prints/Screenshot%20From%202026-06-07%2018-36-36.png" alt="Execução do endpoint GET /api/risk-alerts" width="100%">

### Evidência 04 - REST GET buscar alerta por ID

<img src="prints/Screenshot%20From%202026-06-07%2018-36-58.png" alt="Execução do endpoint GET /api/risk-alerts/{id}" width="100%">

### Evidência 05 - REST POST criar alerta

<img src="prints/Screenshot%20From%202026-06-07%2018-37-22.png" alt="Execução do endpoint POST /api/risk-alerts" width="100%">

### Evidência 06 - REST PUT atualizar alerta

<img src="prints/Screenshot%20From%202026-06-07%2018-39-19.png" alt="Execução do endpoint PUT /api/risk-alerts/{id}" width="100%">

### Evidência 07 - REST GET filtrar por severidade

<img src="prints/Screenshot%20From%202026-06-07%2018-40-13.png" alt="Execução do endpoint GET /api/risk-alerts/severity/{severity}" width="100%">

### Evidência 08 - REST GET filtrar por status

<img src="prints/Screenshot%20From%202026-06-07%2018-40-36.png" alt="Execução do endpoint GET /api/risk-alerts/status/{status}" width="100%">

### Evidência 09 - REST PATCH resolver alerta

<img src="prints/Screenshot%20From%202026-06-07%2018-41-14.png" alt="Execução do endpoint PATCH /api/risk-alerts/{id}/resolve" width="100%">

### Evidência 10 - REST processar alerta via SOAP

<img src="prints/Screenshot%20From%202026-06-07%2018-42-42.png" alt="Execução do endpoint POST /api/risk-alerts/{id}/process-soap" width="100%">

### Evidência 11 - REST consultar risco climático externo

<img src="prints/Screenshot%20From%202026-06-07%2018-46-07.png" alt="Execução do endpoint GET /api/weather-risk" width="100%">

### Evidência 12 - REST validação e tratamento de erro

<img src="prints/Screenshot%20From%202026-06-07%2018-47-21.png" alt="Resposta de erro de validação da API REST" width="100%">

### Evidência 13 - REST DELETE remover alerta

<img src="prints/Screenshot%20From%202026-06-07%2018-48-14.png" alt="Execução do endpoint DELETE /api/risk-alerts/{id}" width="100%">

### Evidência 14 - H2 Console com tabela RISK_ALERTS

<img src="prints/Screenshot%20From%202026-06-07%2018-49-35.png" alt="H2 Console exibindo a tabela RISK_ALERTS" width="100%">

### Evidência 15 - WSDL disponível no navegador

<img src="prints/Screenshot%20From%202026-06-07%2018-50-06.png" alt="WSDL do serviço SOAP disponível no navegador" width="100%">

### Evidência 16 - SOAP getRiskAnalysis

<img src="prints/Screenshot%20From%202026-06-07%2018-56-02.png" alt="Execução da operação SOAP getRiskAnalysis" width="100%">

### Evidência 17 - SOAP processRiskAlert

<img src="prints/Screenshot%20From%202026-06-07%2018-56-12.png" alt="Execução da operação SOAP processRiskAlert" width="100%">

### Evidência 18 - Testes automatizados com sucesso

<img src="prints/Screenshot%20From%202026-06-07%2018-57-16.png" alt="Execução dos testes automatizados com BUILD SUCCESS" width="100%">

---

## 18. Relação com os ODS

A solução está alinhada a Objetivos de Desenvolvimento Sustentável relacionados à inovação, cidades sustentáveis e ação climática.

| ODS | Relação com o projeto |
|---|---|
| ODS 9 - Indústria, Inovação e Infraestrutura | A solução usa arquitetura orientada a serviços, dados espaciais e integração entre sistemas para apoiar infraestruturas críticas. |
| ODS 11 - Cidades e Comunidades Sustentáveis | O monitoramento de enchentes, falhas e riscos ambientais apoia cidades mais resilientes. |
| ODS 13 - Ação Contra a Mudança Global do Clima | A detecção de queimadas, desmatamento e eventos climáticos auxilia na mitigação de impactos ambientais. |

---

## 19. Cobertura Técnica Implementada

| Requisito técnico | Implementação |
|---|---|
| API REST | CRUD completo de `RiskAlert`, filtros, resolução e processamento SOAP. |
| Web Service SOAP | WSDL, XSD, endpoint SOAP e duas operações implementadas. |
| Integração entre serviços | Endpoint REST consome o serviço SOAP interno. |
| Persistência | H2 Database com Spring Data JPA. |
| Validações | Bean Validation nos DTOs de entrada. |
| Tratamento de erros | `@RestControllerAdvice` com respostas padronizadas. |
| Programação Orientada a Objetos | Abstração, encapsulamento, herança e polimorfismo aplicados. |
| Documentação REST | Swagger/OpenAPI disponível localmente. |
| Documentação SOAP | WSDL e exemplos XML documentados. |
| Testes automatizados | JUnit 5, Mockito e MockMvc. |
| Integração externa | Cliente REST para Open-Meteo. |

---

## 20. Conclusão

O DefenseShield Orbital Intelligence demonstra uma solução backend completa e funcional para o contexto Space Connect, integrando tecnologias espaciais simuladas, gestão de riscos, API REST, Web Service SOAP, persistência de dados, validações, documentação técnica e testes automatizados.

A arquitetura adotada separa responsabilidades de forma clara, favorece baixo acoplamento e demonstra interoperabilidade entre serviços por meio de contratos REST/OpenAPI e SOAP/WSDL. A integração REST para SOAP comprova a comunicação entre serviços distribuídos, enquanto a integração externa com Open-Meteo amplia o cenário de uso da aplicação.

A solução atende ao objetivo de transformar dados de monitoramento espacial e ambiental em informações acionáveis para apoiar decisões em situações de risco, contribuindo para inovação tecnológica, infraestrutura resiliente, cidades sustentáveis e resposta a eventos climáticos.
