# 💳 API Gerência de Cartões

Uma aplicação Spring Boot para gerenciar cartões de crédito com arquitetura hexagonal (Clean Architecture).

[![Java](https://img.shields.io/badge/Java-25-orange.svg)](https://adoptopenjdk.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MongoDB](https://img.shields.io/badge/MongoDB-7.0-green.svg)](https://www.mongodb.com/)
[![SQLite](https://img.shields.io/badge/SQLite-3-blue.svg)](https://www.sqlite.org/)

## ✨ Características

- 🏗️ **Arquitetura Hexagonal** (Clean Architecture)
- 🗄️ **Persistência Dupla**: MongoDB + SQLite
- 📚 **Documentação OpenAPI**: Swagger UI integrado
- ✅ **Validação Completa**: Bean Validation em todos os DTOs
- 🔄 **Mappers Automáticos**: MapStruct para conversão de objetos
- 📋 **Lombok**: Redução de boilerplate (getters, setters, builders)
- 🔒 **Type-Safe**: Uso correto de Generics
- 📝 **Bem Documentado**: JavaDoc em todas as classes

## 🚀 Início Rápido

### Pré-requisitos
- Java 25+
- Maven 3.8.9+
- MongoDB 7.0+ (via Docker)

### Instalação

1. Clone o repositório
```bash
cd C:\TrabalhoJavaAndroid\api-gerencia-cartoes
```

2. Limpe e instale as dependências
```bash
mvnw clean install -DskipTests
```

3. Inicie o MongoDB (com Docker)
```bash
docker run -d -p 27017:27017 --name gerencia-cartoes-mongodb mongo:7.0
```

4. Execute a aplicação
```bash
mvnw spring-boot:run
```

5. Acesse o Swagger UI
```
http://localhost:8080/swagger-ui.html
```

## 📚 Documentação

- **[Análise Completa do Projeto](ANALISE_PROJETO.md)** - Estrutura detalhada e componentes
- **[Guia de Configuração](GUIA_CONFIGURACAO.md)** - Setup e exemplos de uso
- **[Relatório Final](RELATORIO_FINAL.md)** - Sumário de todas as correções realizadas

## 🔌 API Endpoints

### Cartões

#### Criar Cartão
```http
POST /api/cartoes
Content-Type: application/json

{
  "nomeTitular": "João Silva",
  "numeroMascarado": "**** **** **** 1234",
  "limiteTotal": 5000.00
}
```

**Resposta** (200 OK):
```json
{
  "id": "664f1b2c9f1e4b3a2c1d0e9f",
  "nomeTitular": "João Silva",
  "numeroMascarado": "**** **** **** 1234",
  "limiteTotal": 5000.00,
  "limiteDisponivel": 5000.00,
  "saldoFaturaAtual": 0.00,
  "compras": []
}
```

#### Registrar Compra
```http
POST /api/cartoes/{id}/compras
Content-Type: application/json

{
  "descricao": "Supermercado",
  "valor": 150.50,
  "categoria": "Alimentação"
}
```

#### Consultar Saldo da Fatura
```http
GET /api/cartoes/{id}/saldo-fatura
```

#### Consultar Limite Disponível
```http
GET /api/cartoes/{id}/limite-disponivel
```

#### Listar Compras
```http
GET /api/cartoes/{id}/compras
```

#### Pagar Fatura
```http
POST /api/cartoes/{id}/pagamento
Content-Type: application/json

{
  "valorPagamento": 500.00
}
```

## 🏗️ Arquitetura

O projeto segue a **Arquitetura Hexagonal** (Clean Architecture):

```
┌──────────────────────────────────────────┐
│     Camada de Apresentação               │
│  (Controllers, DTOs, Mappers)            │
└────────────────┬─────────────────────────┘
                 │
┌────────────────▼─────────────────────────┐
│     Camada de Aplicação                  │
│  (Serviços, Casos de Uso)                │
└────────────────┬─────────────────────────┘
                 │
┌────────────────▼─────────────────────────┐
│     Camada de Domínio (Núcleo)           │
│  (Entidades, Regras de Negócio)          │
└────────────────┬─────────────────────────┘
                 │
┌────────────────▼─────────────────────────┐
│     Camada de Infraestrutura             │
│  (Repositórios, Adaptadores)            │
│  (MongoDB, SQLite)                       │
└──────────────────────────────────────────┘
```

## 🗄️ Banco de Dados

### MongoDB (Primário)
- Armazena cartões e compras
- Acesso rápido e escalável
- URI padrão: `mongodb://localhost:27017/gerencia-cartoes`

### SQLite (Backup)
- Armazena faturas
- Arquivo local: `gerencia-cartoes.db`
- Útil para relatórios offline

## 🔧 Configuração

Edite `src/main/resources/application.yaml`:

```yaml
spring:
  application:
    name: api-gerencia-cartoes
  
  datasource:
    url: jdbc:sqlite:gerencia-cartoes.db
    driver-class-name: org.sqlite.JDBC
  
  data:
    mongodb:
      uri: mongodb://localhost:27017/gerencia-cartoes
  
  server:
    port: 8080
```

## 🧪 Testes

Execute os testes:
```bash
mvnw test
```

Execute um teste específico:
```bash
mvnw test -Dtest=CartaoServiceTest
```

## 🔐 Segurança

- ✅ Validação de entrada com Bean Validation
- ✅ Proteção contra SQL Injection (Spring Data)
- ⚠️ Configure CORS conforme necessário
- ⚠️ Implemente autenticação JWT para produção

## 📦 Dependências Principais

- **Spring Boot 4.1.0** - Framework web
- **Spring Data MongoDB** - Acesso a MongoDB
- **Spring Data JPA** - Acesso a SQLite
- **MapStruct 1.6.0** - Mapeamento automático
- **Lombok** - Redução de boilerplate
- **SpringDoc OpenAPI 2.3.0** - Documentação Swagger
- **Jakarta Validation** - Validação de beans

## 🚀 Deploy

### Build para Produção
```bash
mvnw clean package -DskipTests
```

### Executar JAR
```bash
java -jar target/api-gerencia-cartoes-0.0.1-SNAPSHOT.jar
```

### Docker (Opcional)
```dockerfile
FROM eclipse-temurin:25-jre
COPY target/api-gerencia-cartoes-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 📋 Roadmap

- [ ] Autenticação JWT
- [ ] Controle de acesso por usuário
- [ ] Paginação em endpoints GET
- [ ] Cache com Redis
- [ ] Audit trail
- [ ] Testes automatizados
- [ ] CI/CD pipeline
- [ ] Monitoramento com Prometheus

## 🤝 Contribuições

Contribuições são bem-vindas! Por favor:
1. Faça fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está licenciado sob a Licença MIT - veja o arquivo LICENSE para detalhes.

## 👥 Autor

**API Gerência de Cartões** - Projeto de demonstração de arquitetura limpa com Spring Boot

## 📞 Contato

Para dúvidas ou sugestões, consulte a documentação nos arquivos:
- `ANALISE_PROJETO.md`
- `GUIA_CONFIGURACAO.md`
- `RELATORIO_FINAL.md`

---

**Status**: ✅ Pronto para desenvolvimento e testes  
**Versão**: 0.0.1-SNAPSHOT  
**Java**: 25  
**Spring Boot**: 4.1.0  

Última atualização: 17 de Agosto de 2026

