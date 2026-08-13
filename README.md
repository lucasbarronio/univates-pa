# Programação Avançada

Projeto em Java com Maven para exercícios da disciplina de Programação Avançada, incluindo acesso a banco de dados PostgreSQL e uso de Docker para subir o ambiente de desenvolvimento.

## Stack

- Java 21
- Maven
- PostgreSQL 16
- pgAdmin 4
- Docker e Docker Compose
- Bibliotecas: PostgreSQL JDBC Driver

## Pré-requisitos

Antes de rodar o projeto, confirme que os seguintes itens estão instalados na máquina:

- Java 21
- Maven 3.9+
- Docker
- Docker Compose

## Desenvolvimento

A aplicação usa PostgreSQL localmente e o pgAdmin para visualizar e consultar o banco.

### 1) Subir os containers

```bash
docker compose up -d
```

### 2) Acessar o pgAdmin

Abra no navegador e conecte-se com as credenciais padrão:

```text
http://localhost:8080

admin@admin.com
admin
```

### 3) Compilar o projeto

```bash
mvn compile
```

### 4) Executar uma classe Java

```bash
mvn exec:java -Dexec.mainClass=Aula3.CadastrarVarios
```

## Comandos úteis

```bash
# Encerrar ambiente
docker compose down

# Encerrar ambiente limpando volumes
docker compose down -v

# Limpar build anterior
mvn clean

# Recompilar do zero
mvn clean compile
```
