# 📬 MagaluMS - Sistema de Gerenciamento de Notificações

[![Java](https://img.shields.io/badge/Java-21-orange?logo=java)](https://www.java.com)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-green?logo=spring-boot)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16+-blue?logo=postgresql)](https://www.postgresql.org/)
[![Maven](https://img.shields.io/badge/Maven-Build-success?logo=apache-maven)](https://maven.apache.org/)

Sistema backend para gerenciamento centralizado de notificações através de múltiplos canais (Email, SMS, Push, WhatsApp), com suporte a agendamento automático e rastreamento de status.

## 🎯 Sobre o Projeto

O **MagaluMS** é uma aplicação Spring Boot que oferece uma solução robusta para:

- ✅ **Criar e agendar notificações** através de diferentes canais de comunicação
- ✅ **Rastrear status** das notificações em tempo real (Pendente, Sucesso, Erro, Cancelado)
- ✅ **Processar automaticamente** notificações agendadas via scheduler
- ✅ **Gerenciar canais** de comunicação de forma centralizada
- ✅ **API RESTful** para integração com outros sistemas

## 🏗️ Arquitetura

### Estrutura de Diretórios

```
src/
├── main/
│   ├── java/perondi/magalums/
│   │   ├── config/              # Configurações da aplicação
│   │   │   └── DataLoader.java # Carregamento de dados iniciais
│   │   ├── controller/          # Controllers REST
│   │   │   ├── NotificationController.java
│   │   │   └── dto/
│   │   │       └── SchedulerNotificationDto.java
│   │   ├── entity/              # Entidades JPA
│   │   │   ├── Channel.java
│   │   │   ├── ChannelType.java
│   │   │   ├── Notification.java
│   │   │   ├── Status.java
│   │   │   └── StatusType.java
│   │   ├── repository/          # Repositórios JPA
│   │   │   ├── ChannelRepository.java
│   │   │   ├── NotificationRepository.java
│   │   │   └── StatusRepository.java
│   │   ├── scheduler/           # Agendamento de tarefas
│   │   │   └── MagaluTaskScheduler.java
│   │   ├── service/             # Lógica de negócio
│   │   │   └── NotificationService.java
│   │   └── MagalumsApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/...
```

## 🚀 Como Executar

### Pré-requisitos

- **Java 21+**
- **Maven 3.8+**
- **PostgreSQL 16+**

### 1️⃣ Clone o Repositório

```bash
git clone https://github.com/perondi09/magalums.git
cd magalums
```

### 2️⃣ Configure as Variáveis de Ambiente

Copie o arquivo `.env.example` para `.env` e configure suas credenciais:

```bash
cp .env.example .env
```

**Edite o `.env` com suas configurações:**

```env
DB_URL=jdbc:postgresql://localhost:5432/magalums
DB_USER=seu_usuario
DB_PASSWORD=sua_senha
```

### 3️⃣ Configure o `application.properties`

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

### 4️⃣ Instale as Dependências

```bash
mvn clean install
```

### 5️⃣ Execute a Aplicação

```bash
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`

## 📚 Endpoints da API

### 🔔 Notificações

#### Criar/Agendar Notificação

```bash
POST /notifications
Content-Type: application/json

{
  "dateTime": "2026-06-07T12:00:00",
  "destination": "usuario@email.com",
  "message": "Bem-vindo ao sistema!",
  "channel": "EMAIL"
}
```

**Resposta:** `202 Accepted`

---

#### Listar Notificação por ID

```bash
GET /notifications/{notification_id}
```

**Resposta:** `200 OK`

```json
{
  "notification_id": 102,
  "timestamp": "2026-06-06T22:25:00",
  "destination": "usuario@email.com",
  "message": "Bem-vindo ao sistema!",
  "channel": {
    "channel_id": 1,
    "description": "Email",
    "type": "EMAIL"
  },
  "status": {
    "status_id": 2,
    "status": "Success",
    "type": "SUCCESS"
  }
}
```

---

#### Cancelar Notificação

```bash
DELETE /notifications/{notification_id}
```

**Resposta:** `204 No Content`

---

## 🔄 Tipos de Status

| Status | Descrição |
|--------|-----------|
| **PENDING** | Aguardando processamento |
| **SUCCESS** | Enviada com sucesso |
| **ERROR** | Erro no envio |
| **CANCELED** | Cancelada pelo usuário |

## 📡 Canais Disponíveis

| Canal | ID | Descrição |
|-------|-----|-----------|
| **EMAIL** | 1 | Envio via Email |
| **SMS** | 2 | Envio via SMS |
| **PUSH** | 3 | Notificação Push |
| **WHATSAPP** | 4 | Envio via WhatsApp |

## ⏱️ Scheduler (Agendamento Automático)

O sistema executa um scheduler **a cada 1 minuto** que:

1. Busca notificações com status `PENDING` ou `ERROR`
2. Verifica o horário agendado
3. Processa e atualiza o status para `SUCCESS` ou `ERROR`

**Logs do Scheduler:**

```
2026-06-07T12:00:00 INFO  [scheduler] ========== Iniciando scheduler checkAndSend ==========
2026-06-07T12:00:00 INFO  [service] Enviando notificação ID: 102, destination: usuario@email.com
2026-06-07T12:00:00 INFO  [service] Notificação ID: 102 atualizada para SUCCESS
2026-06-07T12:00:00 INFO  [scheduler] ========== Finalizando scheduler checkAndSend ==========
```

## 🗂️ Modelo de Dados

### Notification (Notificação)

```
┌─────────────────────────────┐
│     Notification            │
├─────────────────────────────┤
│ notification_id (PK)        │
│ timestamp (DateTime)        │
│ destination (String)        │
│ message (String)            │
│ channel_id (FK)             │
│ status_id (FK)              │
└─────────────────────────────┘
        ↓           ↓
    Channel      Status
```

### Relacionamentos

- **Notification** → **Channel** (ManyToOne)
- **Notification** → **Status** (ManyToOne)

## 🛠️ Tecnologias Utilizadas

- **Spring Boot 4.0.6** - Framework web
- **Spring Data JPA** - Persistência de dados
- **Hibernate ORM 7.2.12** - Mapeamento objeto-relacional
- **PostgreSQL 16** - Banco de dados relacional
- **Lombok** - Redução de boilerplate
- **Maven** - Gerenciamento de dependências
- **SLF4J** - Logging

## 📝 Exemplos de Uso

### Exemplo 1: Agendar Notificação de Email

```bash
curl -X POST http://localhost:8080/notifications \
  -H "Content-Type: application/json" \
  -d '{
    "dateTime": "2026-06-07T14:30:00",
    "destination": "cliente@example.com",
    "message": "Sua compra foi confirmada!",
    "channel": "EMAIL"
  }'
```

### Exemplo 2: Verificar Status da Notificação

```bash
curl http://localhost:8080/notifications/1
```

### Exemplo 3: Cancelar Notificação Agendada

```bash
curl -X DELETE http://localhost:8080/notifications/1
```

## 🔐 Segurança

### Proteção de Dados Sensíveis

As credenciais do banco de dados são gerenciadas através de variáveis de ambiente:

- **`DB_PASSWORD`** - Senha do banco (não versionada)
- **`DB_USER`** - Usuário do banco
- **`DB_URL`** - URL de conexão

**Arquivo `.env` não é versionado** - Configure localmente conforme `.env.example`

## 📊 Monitoramento e Logs

Configure o nível de logging em `application.properties`:

```properties
logging.level.perondi.magalums=DEBUG
logging.level.perondi.magalums.scheduler=INFO
logging.level.perondi.magalums.service=INFO
```

### Níveis de Log

- **DEBUG** - Informações de debug (filtros, comparações)
- **INFO** - Eventos importantes (criação, envio, atualização)
- **WARN** - Avisos
- **ERROR** - Erros

## 🤝 Contribuindo

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👨‍💻 Autor

**Diego Perondi**

- GitHub: [@perondi09](https://github.com/perondi09)
- LinkedIn: [diego-perondi](https://linkedin.com/in/diego-perondi)

## 📮 Inspiração

Este projeto foi desenvolvido como uma solução de gerenciamento de notificações, inspirado nas melhores práticas de backend identificadas no desafio [buildrun-desafio-backend-magalu](https://github.com/buildrun-tech/buildrun-desafio-backend-magalu).

## 🚨 Problemas Conhecidos

- O scheduler processa todas as notificações a cada minuto (considere usar queries otimizadas em produção)
- A simulação de envio é aleatória (implemente integrações reais com provedores)

## 💡 Melhorias Futuras

- [ ] Integração com provedores reais (SendGrid, Twilio, Firebase)
- [ ] Autenticação e autorização (JWT)
- [ ] Documentação com Swagger/OpenAPI
- [ ] Testes unitários e integração (JUnit 5, TestContainers)
- [ ] Retry mechanism para notificações com erro
- [ ] Relatórios de entrega
- [ ] Websockets para atualizações em tempo real

---

**Desenvolvido com ❤️ por Diego Perondi**

