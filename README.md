# SaaS AI Automation Platform

A full-stack AI automation platform built with Spring Boot and React. Create AI agents, assign tasks, and chat with an AI assistant - all in real-time.

## Tech Stack

### Backend
- **Framework**: Spring Boot 3.5.0
- **Language**: Java 25
- **Database**: PostgreSQL
- **Security**: Spring Security + JWT
- **WebSocket**: STOMP over SockJS
- **AI Integration**: MinMax API (ready for configuration)

### Frontend
- **Framework**: React 18 + Vite
- **Language**: TypeScript
- **Styling**: Tailwind CSS
- **State Management**: Zustand
- **HTTP Client**: Axios
- **WebSocket**: STOMP.js

### DevOps
- **Container**: Docker (PostgreSQL)

---

## Prerequisites

- Java 25
- Node.js 18+
- Docker Desktop

---

## Quick Start

## set .env 

### 1. Start PostgreSQL
```bash
cd docker
docker-compose up -d
```

### 2. Start Backend
```bash
cd backend
mvn spring-boot:run
```
Backend available at: `http://localhost:8080`

### 3. Start Frontend
```bash
cd frontend
npm install
npm run dev
```
Frontend available at: `http://localhost:5173`

---

## API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login user |

### Agents
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/agents` | List all agents |
| POST | `/api/agents` | Create new agent |
| DELETE | `/api/agents/{id}` | Delete agent |

### Tasks
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tasks/agent/{agentId}` | List tasks by agent |
| POST | `/api/tasks` | Create new task |
| GET | `/api/tasks/{id}` | Get task details |
| DELETE | `/api/tasks/{id}` | Delete task |

### Chat
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/chat` | Send message to AI |
| GET | `/api/chat/history` | Get chat history |

---

## API Examples

### Register User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"user@test.com","password":"password123"}'
```
Response:
```json
{
  "token": "eyJhbGc...",
  "email": "user@test.com",
  "userId": 1
}
```

### Create Agent
```bash
curl -X POST http://localhost:8080/api/agents \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN" \
  -d '{"name":"My Agent","goal":"Automate tasks"}'
```

### Create Task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN" \
  -d '{"title":"Hello","description":"Test task","agentId":1}'
```

### Chat with AI
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN" \
  -d '{"message":"Hello AI"}'
```

---

## WebSocket Events

Connect to `/ws` endpoint using STOMP over SockJS.

### Subscribe
```
/topic/user-{userId}
```

### Task Update Message
```json
{
  "taskId": 1,
  "status": "COMPLETED",
  "result": "..."
}
```

---

## Configuration

### Backend (application.properties)
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/saas_ai
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### Environment Variables (for production)
```
MINMAX_API_KEY=your-api-key-here
JWT_SECRET=your-secret-key
```

---

## Project Structure

```
├── backend/
│   ├── src/main/java/com/saas/ai/
│   │   ├── controller/   # REST endpoints
│   │   ├── service/     # Business logic
│   │   ├── entity/     # JPA entities
│   │   ├── dto/        # Data transfer objects
│   │   ├── security/   # JWT auth
│   │   ├── config/     # WebSocket, etc.
│   │   └── exception/ # Custom exceptions
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   │   ├── components/  # UI components
│   │   ├── pages/      # Page components
│   │   ├── hooks/     # React hooks
│   │   ├── services/  # API calls
│   │   ├── types/    # TypeScript types
│   │   └── context/  # React context
│   └── package.json
│
├── docker/
│   └── docker-compose.yml
│
└── README.md
```

---

## Features

- User authentication (register/login)
- JWT token-based security
- Route protection
- Global error handling
- Create/manage AI agents
- Create/manage tasks
- Real-time task processing
- WebSocket updates
- Chat with AI
- Toast notifications
- Modern dark UI

---

## Known Limitations

- AI uses simulated responses (configure MinMax API for production)
- No email verification
- No password reset

---

## License

MIT