#!/bin/bash
# Script de configuração do projeto API Gerência de Cartões

echo "================================"
echo "API Gerência de Cartões - Setup"
echo "================================"
echo ""

# 1. Limpar cache Maven
echo "1️⃣  Limpando cache Maven..."
mvn clean

echo ""
echo "2️⃣  Baixando dependências..."
mvn dependency:resolve

echo ""
echo "3️⃣  Instalando projeto..."
mvn install -DskipTests

echo ""
echo "4️⃣  Iniciando MongoDB (requer Docker)..."
docker run -d -p 27017:27017 --name mongodb mongo:7.0 2>/dev/null || echo "⚠️  MongoDB já está em execução ou Docker não está disponível"

echo ""
echo "5️⃣  Compilando projeto..."
mvn compile

echo ""
echo "✅ Setup concluído!"
echo ""
echo "Para executar o projeto:"
echo "  mvn spring-boot:run"
echo ""
echo "Swagger estará disponível em:"
echo "  http://localhost:8080/swagger-ui.html"

