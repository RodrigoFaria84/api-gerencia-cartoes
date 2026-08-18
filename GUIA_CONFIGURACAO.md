# 🚀 Guia de Configuração e Uso

## Requisitos do Sistema

- **Java**: OpenJDK 25 (instalado)
- **Maven**: 3.8.9 ou superior
- **MongoDB**: 7.0+ (via Docker)
- **SQLite**: Automático (JDBC)

---

## 1️⃣ Configuração Inicial

### Passo 1: Atualizar Dependências Maven
```powershell
cd C:\TrabalhoJavaAndroid\api-gerencia-cartoes
mvnw.cmd clean
mvnw.cmd dependency:resolve
```

### Passo 2: Instalar Projeto
```powershell
mvnw.cmd install -DskipTests
```

### Passo 3: Iniciar MongoDB (com Docker)
```bash
docker run -d -p 27017:27017 --name gerencia-cartoes-mongodb mongo:7.0
```

Ou usando Podman:
```bash
podman run -d -p 27017:27017 --name gerencia-cartoes-mongodb mongo:7.0
```

---

## 2️⃣ Executar o Projeto

### Option 1: Maven Spring Boot Plugin
```powershell
mvnw.cmd spring-boot:run
```

### Option 2: IDE (IntelliJ IDEA / Eclipse)
1. Abrir a classe `ApiGerenciaCartoesApplication.java`
2. Clicar em "Run" ou pressionar `Shift + F10` (IntelliJ)

### Option 3: Build e Executar JAR
```powershell
mvnw.cmd package -DskipTests
java -jar target/api-gerencia-cartoes-0.0.1-SNAPSHOT.jar
```

---

## 3️⃣ Acessar a Aplicação

**URL Base**: `http://localhost:8080`

### Swagger UI
```
http://localhost:8080/swagger-ui.html
```

### OpenAPI JSON
```
http://localhost:8080/v3/api-docs
```

### Health Check
```
http://localhost:8080/actuator/health
```

---

## 4️⃣ Exemplos de Requisições

### Criar Cartão
```bash
curl -X POST http://localhost:8080/api/cartoes \
  -H "Content-Type: application/json" \
  -d '{
    "nomeTitular": "João Silva",
    "numeroMascarado": "**** **** **** 1234",
    "limiteTotal": 5000.00
  }'
```

### Registrar Compra
```bash
curl -X POST http://localhost:8080/api/cartoes/{id}/compras \
  -H "Content-Type: application/json" \
  -d '{
    "descricao": "Supermercado",
    "valor": 150.50,
    "categoria": "Alimentação"
  }'
```

### Consultar Saldo
```bash
curl http://localhost:8080/api/cartoes/{id}/saldo-fatura
```

### Consultar Limite
```bash
curl http://localhost:8080/api/cartoes/{id}/limite-disponivel
```

### Listar Compras
```bash
curl http://localhost:8080/api/cartoes/{id}/compras
```

### Pagar Fatura
```bash
curl -X POST http://localhost:8080/api/cartoes/{id}/pagamento \
  -H "Content-Type: application/json" \
  -d '{
    "valorPagamento": 500.00
  }'
```

---

## 5️⃣ Estrutura de Aplicação

### Camadas da Arquitetura

```
┌─────────────────────────────────────────┐
│     REST API / Controllers              │
│  (CartaoController)                     │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│   Interface Adapters (DTOs)             │
│  (CartaoCreditoDTO, Mappers)            │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│   Application Layer (Serviços)          │
│  (CartaoService)                        │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│   Domain Layer (Lógica de Negócio)      │
│  (CartaoCredito, Compra)                │
│  (Portas)                               │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│   Infrastructure (Adaptadores)          │
│  (CartaoRepositoryAdapter)              │
│  (MongoDB, SQLite)                      │
└─────────────────────────────────────────┘
```

---

## 6️⃣ Resolução de Problemas

### Erro: "MongoDB não consegue conectar"
**Solução**: Verificar se MongoDB está rodando
```bash
# Verificar se está em execução
docker ps | grep mongodb

# Reiniciar se necessário
docker restart gerencia-cartoes-mongodb
```

### Erro: "Porta 8080 já em uso"
**Solução**: Mudar porta em `application.yaml`
```yaml
server:
  port: 8081  # Mudou de 8080 para 8081
```

### Erro: "Cannot resolve symbol 'MapStruct'"
**Solução**: 
1. Limpar cache IDE
2. Rebuildar projeto
3. Recarregar Maven
```powershell
mvnw.cmd clean compile
```

### Erro: "Cannot resolve symbol 'mongodb'"
**Solução**: Verificar se a dependência está no pom.xml
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-mongodb</artifactId>
</dependency>
```

---

## 7️⃣ Testes

### Executar Testes
```powershell
mvnw.cmd test
```

### Testes com Coverage
```powershell
mvnw.cmd test -P coverage
```

### Teste Específico
```powershell
mvnw.cmd test -Dtest=CartaoServiceTest
```

---

## 8️⃣ Build e Deploy

### Build para Produção
```powershell
mvnw.cmd clean package -DskipTests
```

### Executar JAR
```powershell
java -jar target/api-gerencia-cartoes-0.0.1-SNAPSHOT.jar
```

### Com Variáveis de Ambiente
```bash
set SPRING_DATA_MONGODB_URI=mongodb://seu-host:27017/gerencia-cartoes
java -jar target/api-gerencia-cartoes-0.0.1-SNAPSHOT.jar
```

---

## 9️⃣ Documentação

- **Análise Completa**: Veja `ANALISE_PROJETO.md`
- **OpenAPI Docs**: `http://localhost:8080/v3/api-docs`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`

---

## 🔟 Roadmap Futuro

- [ ] Implementar autenticação JWT
- [ ] Adicionar cache Redis
- [ ] Implementar paginação
- [ ] Testes automatizados completos
- [ ] Docker Compose para todo stack
- [ ] CI/CD com GitHub Actions
- [ ] Monitoramento com Prometheus/Grafana
- [ ] Rate limiting
- [ ] Audit trail de operações

---

## ❓ Dúvidas?

Verifique a seção de resolução de problemas acima ou consulte a documentação das dependências:
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Data MongoDB](https://spring.io/projects/spring-data-mongodb)
- [MapStruct](https://mapstruct.org/)
- [Lombok](https://projectlombok.org/)
- [OpenAPI/Swagger](https://swagger.io/)

---

**Última atualização**: 17/08/2026
**Versão do Projeto**: 0.0.1-SNAPSHOT

