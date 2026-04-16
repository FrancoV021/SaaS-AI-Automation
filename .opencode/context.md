# 🧠 PROJECT CONTEXT — SaaS IA Multi-Agente

## 📌 DESCRIPCIÓN DEL PROYECTO
SaaS de automatización con IA basado en multi-agentes.

Permite:
- Crear agentes personalizados
- Ejecutar tareas complejas
- Automatizar workflows con IA
- Mantener historial de ejecuciones
- Chat con contexto

---

## ⚙️ STACK TECNOLÓGICO

### Backend
- Java 21
- Spring Boot 3.x
- Spring Security (JWT)
- Spring Data JPA

### Frontend
- React (Vite)
- Tailwind CSS

### Base de Datos
- PostgreSQL

### IA
- Ollama
- Modelo: LLaMA 3 / Mistral

### Infraestructura
- Docker
- WebSockets

---

## 🧱 ARQUITECTURA

Sistema compuesto por:

- Frontend (React)
- Backend (Spring Boot)
- Base de datos relacional
- Motor IA (Ollama)
- Orquestador de agentes
- Sistema multi-agente
- Memoria (embeddings futura)

---

## 🤖 SISTEMA DE AGENTES

### Orchestrator
Coordina todos los agentes y controla el flujo.

### Backend Agent
Construye API REST y lógica de negocio.

### Frontend Agent
Construye UI y consume APIs.

### Database Agent
Diseña estructura de datos.

### AI Agent
Integra Ollama y diseña prompts.

### Test Agent
Valida sistema.

### DevOps Agent
Docker y entorno.

---

## 🗄️ MODELO DE DATOS (RESUMIDO)

### User
- id
- email
- password
- plan (FREE / PRO)

### Agent
- id
- name
- goal
- user_id

### Task
- id
- title
- status

### TaskStep
- id
- agent
- input
- output

### Chat / Message
- conversaciones IA

---

## 🔁 FLUJO PRINCIPAL

1. Usuario crea tarea
2. Orchestrator divide trabajo
3. Agentes ejecutan tareas
4. IA procesa con Ollama
5. Resultados se guardan
6. Usuario visualiza en tiempo real

---

## 🧠 ESTADO ACTUAL DEL PROYECTO

### ✅ COMPLETADO
- Definición de arquitectura
- Diseño multi-agente
- agent.md creado
- agents.md creado
- context.md creado

### 🔄 EN PROGRESO
- Inicio de implementación backend

### ⏳ PENDIENTE
- Auth JWT
- CRUD entidades
- Integración con Ollama
- Orquestador funcional
- Frontend
- WebSockets
- Memoria (embeddings)
- Deploy

---

## 🧭 ROADMAP

### FASE 1
- Backend base
- DB conexión
- Entidades
- CRUD

### FASE 2
- Auth JWT

### FASE 3
- Integración IA (Ollama)

### FASE 4
- Orquestador básico

### FASE 5
- Frontend

### FASE 6
- Tiempo real (WebSockets)

### FASE 7
- Multi-agente avanzado

### FASE 8
- Memoria (vector DB)

### FASE 9
- Deploy (Docker)

---

## ⚠️ DECISIONES IMPORTANTES

- Arquitectura en capas (Controller → Service → Repository)
- Uso de DTOs obligatorio
- Orquestador central
- IA local con Ollama (no APIs externas)
- PostgreSQL como DB principal

---

## 🚨 REGLAS DEL PROYECTO

- No romper arquitectura
- Mantener consistencia backend/frontend
- Validar antes de avanzar
- Código limpio obligatorio

---

## 🧠 NOTAS IMPORTANTES

- Priorizar MVP funcional antes de complejidad
- Primero 1 agente → luego multi-agente
- No implementar memoria hasta tener flujo base

---

## 📝 LOG DE SESIONES

### SESIÓN 1
- Definición completa del sistema SaaS
- Diseño arquitectura
- Creación de agent.md
- Creación de agents.md
- Creación de context.md

---

## 🔄 INSTRUCCIÓN PARA EL ORCHESTRATOR

Antes de cada acción:
1. Leer este archivo
2. Entender estado actual
3. Proponer siguiente paso lógico
4. Actualizar este archivo luego de cada avance