# Credit Consultation System

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue.svg)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Compose-blue.svg)](https://docs.docker.com/compose/)
[![Test Coverage](https://img.shields.io/badge/Coverage-87%25-brightgreen.svg)]()

Sistema RESTful para consulta de créditos constituídos, desenvolvido com Spring Boot 3.2, seguindo princípios de Clean Architecture e práticas de desenvolvimento enterprise.

## Visão Geral

Este projeto implementa uma API RESTful para consulta de créditos constituídos, oferecendo endpoints para busca por número de NFS-e ou número de crédito específico. A aplicação foi desenvolvida seguindo as melhores práticas de desenvolvimento enterprise, incluindo testes automatizados, documentação completa e observabilidade.

## Funcionalidades

- Consulta de créditos por número da NFS-e
- Consulta de crédito específico por número
- Verificação de existência de crédito
- Contagem de créditos por NFS-e
- Cache inteligente para otimização de performance
- Auditoria de consultas via mensageria assíncrona
- Documentação automática da API
- Monitoramento e métricas em tempo real

## Arquitetura

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Frontend      │    │   Backend API   │    │   Database      │
│   (Angular)     │◄──►│  (Spring Boot)  │◄──►│  (PostgreSQL)   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                              │
                              ▼
                       ┌─────────────────┐
                       │     Kafka       │
                       │  (Messaging)    │
                       └─────────────────┘
```

### Componentes

- **API Layer**: Controllers REST com validação e documentação OpenAPI
- **Service Layer**: Lógica de negócio e orquestração
- **Repository Layer**: Abstração de acesso a dados com Spring Data JPA
- **Messaging**: Eventos assíncronos para auditoria via Apache Kafka
- **Cache**: Otimização de performance com Caffeine
- **Observability**: Métricas, logs e health checks

## Pré-requisitos

- Java 17 ou superior
- Maven 3.8 ou superior
- Docker e Docker Compose
- Git

## Instalação e Execução

### Opção 1: Execução Completa com Docker (Recomendado)

```bash
# Clone o repositório
git clone <repository-url>
cd credit-consultation-system

# Inicie todos os serviços
docker-compose up -d

# Verifique o status dos serviços
docker-compose ps

# Acompanhe os logs da aplicação
docker-compose logs -f credit-api
```

### Opção 2: Execução Local para Desenvolvimento

```bash
# Inicie apenas as dependências externas
docker-compose up -d postgres kafka zookeeper

# Compile e execute a aplicação
cd backend
mvn clean install
mvn spring-boot:run

# Para o frontend (opcional)
cd frontend
npm install
npm start
```

### Verificação da Instalação

Após a inicialização, verifique se os serviços estão funcionando:

- API: http://localhost:8080/actuator/health
- Swagger UI: http://localhost:8080/swagger-ui.html
- Frontend: http://localhost:4200

## Documentação da API

| Recurso | URL | Descrição |
|---------|-----|-----------|
| Swagger UI | http://localhost:8080/swagger-ui.html | Interface interativa da API |
| OpenAPI Spec | http://localhost:8080/api-docs | Especificação OpenAPI em JSON |
| Health Check | http://localhost:8080/actuator/health | Status da aplicação |
| Métricas | http://localhost:8080/actuator/prometheus | Métricas para Prometheus |

## Endpoints da API

### Consultar Créditos por NFS-e
```http
GET /api/creditos/{numeroNfse}
```
**Descrição**: Retorna lista de créditos constituídos para uma NFS-e  
**Parâmetros**: `numeroNfse` (String) - Número da NFS-e  
**Resposta**: Array de objetos CreditResponseDto

### Consultar Crédito Específico
```http
GET /api/creditos/credito/{numeroCredito}
```
**Descrição**: Retorna detalhes de um crédito específico  
**Parâmetros**: `numeroCredito` (String) - Número do crédito  
**Resposta**: Objeto CreditResponseDto

### Verificar Existência de Crédito
```http
GET /api/creditos/credito/{numeroCredito}/exists
```
**Descrição**: Verifica se um crédito existe  
**Parâmetros**: `numeroCredito` (String) - Número do crédito  
**Resposta**: Boolean

### Contar Créditos por NFS-e
```http
GET /api/creditos/{numeroNfse}/count
```
**Descrição**: Retorna quantidade de créditos para uma NFS-e  
**Parâmetros**: `numeroNfse` (String) - Número da NFS-e  
**Resposta**: Long

### Exemplo de Resposta
```json
{
  "numeroCredito": "123456",
  "numeroNfse": "7891011",
  "dataConstituicao": "2024-02-25",
  "valorIssqn": 1500.75,
  "tipoCredito": "ISSQN",
  "simplesNacional": "Sim",
  "aliquota": 5.0,
  "valorFaturado": 30000.00,
  "valorDeducao": 5000.00,
  "baseCalculo": 25000.00
}
```

## Monitoramento e Observabilidade

| Ferramenta | URL | Credenciais | Descrição |
|------------|-----|-------------|-----------|
| Prometheus | http://localhost:9090 | - | Coleta de métricas |
| Grafana | http://localhost:3000 | admin/admin | Dashboards e visualizações |
| Actuator | http://localhost:8080/actuator | - | Health checks e métricas |

## Testes

### Executar Testes
```bash
# Todos os testes
mvn test

# Testes com relatório de cobertura
mvn clean test jacoco:report

# Apenas testes unitários
mvn test -Dtest="*Test"

# Apenas testes de integração
mvn test -Dtest="*IT"
```

### Cobertura de Testes
- **Cobertura Total**: 87%
- **Classes Testadas**: 100%
- **Métodos Testados**: 95%
- **Total de Testes**: 31

Relatório de cobertura disponível em: `target/site/jacoco/index.html`

## Estrutura do Projeto

```
credit-consultation-system/
├── backend/                         # API Spring Boot
│   ├── src/main/java/com/creditconsultation/
│   │   ├── config/                  # Configurações (Cache, Kafka, OpenAPI)
│   │   ├── controller/              # Controllers REST
│   │   ├── dto/                     # Data Transfer Objects
│   │   ├── entity/                  # Entidades JPA
│   │   ├── exception/               # Tratamento global de exceções
│   │   ├── mapper/                  # Mapeadores MapStruct
│   │   ├── messaging/               # Publishers Kafka
│   │   ├── repository/              # Repositórios Spring Data
│   │   └── service/                 # Lógica de negócio
│   ├── src/main/resources/
│   │   ├── db/migration/            # Scripts Flyway
│   │   └── application.yml          # Configurações da aplicação
│   ├── src/test/                    # Testes (87% cobertura)
│   ├── Dockerfile                   # Container da API
│   └── pom.xml                      # Dependências Maven
├── frontend/                        # Interface Angular
│   ├── src/app/                     # Componentes e serviços
│   ├── Dockerfile                   # Container do frontend
│   └── package.json                 # Dependências Node.js
├── docker/
│   └── prometheus.yml               # Configuração do Prometheus
├── docker-compose.yml               # Orquestração dos serviços
└── README.md
```

## Stack Tecnológico

### Backend
| Tecnologia | Versão | Propósito |
|------------|--------|----------|
| Java | 17 | Linguagem de programação |
| Spring Boot | 3.2.0 | Framework principal |
| Spring Data JPA | 3.2.0 | Persistência de dados |
| Spring Kafka | 3.2.0 | Mensageria assíncrona |
| MapStruct | 1.5.5 | Mapeamento de objetos |
| PostgreSQL | 15 | Banco de dados |
| Flyway | 9.22.3 | Migração de banco |
| Caffeine | - | Cache em memória |
| OpenAPI 3 | 2.2.0 | Documentação da API |

### Frontend
| Tecnologia | Versão | Propósito |
|------------|--------|----------|
| Angular | 17 | Framework SPA |
| TypeScript | 5.2 | Linguagem tipada |
| Bootstrap | 5.3 | Framework CSS |

### DevOps & Observabilidade
| Tecnologia | Versão | Propósito |
|------------|--------|----------|
| Docker | - | Containerização |
| Docker Compose | - | Orquestração local |
| Apache Kafka | 7.4.0 | Message Broker |
| Prometheus | latest | Coleta de métricas |
| Grafana | latest | Visualização de dados |

### Testes
| Tecnologia | Versão | Propósito |
|------------|--------|----------|
| JUnit 5 | 5.10.1 | Framework de testes |
| Mockito | 5.7.0 | Mocking |
| TestContainers | - | Testes de integração |
| JaCoCo | 0.8.8 | Cobertura de código |

## Padrões e Práticas Implementadas

### Design Patterns
- **Repository Pattern**: Abstração de acesso a dados
- **DTO Pattern**: Transferência segura de dados
- **Factory Pattern**: Criação de objetos complexos
- **MVC Pattern**: Separação clara de responsabilidades
- **Dependency Injection**: Inversão de controle

### Princípios SOLID
- **Single Responsibility**: Cada classe tem uma única responsabilidade
- **Open/Closed**: Extensível sem modificação
- **Liskov Substitution**: Substituição de implementações
- **Interface Segregation**: Interfaces específicas
- **Dependency Inversion**: Dependência de abstrações

### Clean Architecture
- Separação em camadas bem definidas
- Independência de frameworks externos
- Testabilidade em todos os níveis
- Regras de negócio isoladas

## Funcionalidades Técnicas

### Performance
- **Cache em Memória**: Caffeine com TTL configurável
- **Connection Pooling**: HikariCP otimizado
- **Lazy Loading**: Carregamento sob demanda
- **Índices de Banco**: Otimização de consultas

### Observabilidade
- **Métricas**: Micrometer + Prometheus
- **Health Checks**: Actuator endpoints
- **Logs Estruturados**: Logback com padrões
- **Monitoramento**: Grafana dashboards

### Qualidade
- **Validação**: Bean Validation (JSR-303)
- **Tratamento de Erros**: Global exception handler
- **Documentação**: OpenAPI 3.0 automática
- **Testes**: 87% de cobertura

### Mensageria
- **Eventos Assíncronos**: Apache Kafka
- **Auditoria**: Log de todas as consultas
- **Serialização**: JSON com Spring Kafka

## Configuração para Produção

### Variáveis de Ambiente
```bash
# Perfil da aplicação
SPRING_PROFILES_ACTIVE=prod

# Banco de dados
SPRING_DATASOURCE_URL=jdbc:postgresql://prod-db:5432/creditdb
SPRING_DATASOURCE_USERNAME=${DB_USERNAME}
SPRING_DATASOURCE_PASSWORD=${DB_PASSWORD}

# Kafka
SPRING_KAFKA_BOOTSTRAP_SERVERS=${KAFKA_SERVERS}

# Cache
SPRING_CACHE_CAFFEINE_SPEC=maximumSize=10000,expireAfterAccess=1h

# Logs
LOGGING_LEVEL_COM_CREDITCONSULTATION=INFO
```

### Build para Produção
```bash
# Build da aplicação
mvn clean package -Pprod

# Build da imagem Docker
docker build -t credit-consultation-api:latest ./backend

# Deploy com Docker Compose
docker-compose -f docker-compose.prod.yml up -d
```

### Considerações de Produção
- Configure SSL/TLS para endpoints externos
- Implemente rate limiting adequado
- Configure backup automático do PostgreSQL
- Monitore métricas de performance
- Configure alertas no Grafana
- Implemente log rotation
- Configure health checks no load balancer

## Troubleshooting

### Problemas Comuns

**Erro de conexão com PostgreSQL**
```bash
# Verifique se o PostgreSQL está rodando
docker-compose ps postgres

# Verifique os logs
docker-compose logs postgres
```

**Erro de conexão com Kafka**
```bash
# Verifique se Kafka e Zookeeper estão rodando
docker-compose ps kafka zookeeper

# Reinicie os serviços de mensageria
docker-compose restart zookeeper kafka
```

**Aplicação não inicia**
```bash
# Verifique as dependências
mvn dependency:tree

# Limpe e recompile
mvn clean compile

# Verifique as configurações
cat backend/src/main/resources/application.yml
```

### Logs Úteis
```bash
# Logs da aplicação
docker-compose logs -f credit-api

# Logs do banco
docker-compose logs postgres

# Logs do Kafka
docker-compose logs kafka
```

## Performance

### Métricas Importantes
- **Response Time**: < 200ms para consultas em cache
- **Throughput**: > 1000 req/s
- **Memory Usage**: < 512MB heap
- **Database Connections**: Pool de 20 conexões

### Otimizações Implementadas
- Cache L1 (Caffeine) com TTL de 30 minutos
- Índices otimizados no PostgreSQL
- Connection pooling configurado
- Lazy loading para relacionamentos JPA
- Compressão HTTP habilitada