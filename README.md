# Expense Tracker

Aplicacion full-stack para registrar gastos por categoria, listar, eliminar y ver el total filtrado.

## Stack

- Backend: Spring Boot, H2, JPA
- Frontend: Vite + TypeScript

## Estructura

- `expense-tracker-backend/` API REST y base de datos en memoria
- `expense-tracker-frontend/` UI web

## Endpoints

- `POST /expenses`
- `GET /expenses`
- `GET /expenses?category=FOOD|TRANSPORT|ENTERTAINMENT|OTHER`
- `DELETE /expenses/{id}`
- `GET /expenses/total`
- `GET /expenses/total?category=FOOD|TRANSPORT|ENTERTAINMENT|OTHER`

## Desarrollo local

### Backend

Desde `expense-tracker-backend`:

```
./mvnw spring-boot:run
```

Servidor en `http://localhost:8080`.

### Frontend

Desde `expense-tracker-frontend`:

```
npm install
npm run dev
```

App en `http://localhost:5173`.

## Notas

- CORS habilitado solo para `http://localhost:5173` en el controlador.
- La base de datos es H2 en memoria, se reinicia al reiniciar el backend.
