# Policy Overview Dashboard

A policy overview dashboard for an insurance claims processing system.

- **Frontend:** React + TypeScript (Vite), Tailwind CSS, Recharts, TanStack Query
- **Backend:** Java 21 / Spring Boot 3.3, serving in-memory mock data (no database)

## Features

| Widget | Description | Endpoint |
|---|---|---|
| Policy Overview | KPI cards: policies, premium, claims, open claims, paid out, claims ratio | `GET /api/overview` |
| Analysis by Category | Bar chart of claimed amount per line of business | `GET /api/analysis/by-category` |
| Recent Transactions | Table of latest claims with status badges | `GET /api/transactions/recent?limit=10` |
| Budget vs Actual | Grouped bar chart: budgeted vs actual payouts per category | `GET /api/budget-vs-actual` |

## Project structure

```
Day 1/
├── backend/    # Spring Boot (Maven wrapper included)
└── frontend/   # Vite React + TS
```

## Prerequisites

- **JDK 21** — `JAVA_HOME` must point at the JDK (e.g. `C:\Program Files\Java\jdk-21.0.11`).
  Maven is **not** required; the project ships with the Maven Wrapper (`mvnw` / `mvnw.cmd`).
- **Node.js 18+** and npm.

## Running

### 1. Backend (port 8080)

```powershell
cd "backend"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21.0.11"   # adjust if needed
.\mvnw.cmd spring-boot:run
```

Verify: `curl http://localhost:8080/api/overview`

### 2. Frontend (port 5173)

```powershell
cd "frontend"
npm install      # first time only
npm run dev
```

Open http://localhost:5173. The Vite dev server proxies `/api/*` to the backend on :8080.

### Production build (frontend)

```powershell
cd "frontend"
npm run build    # tsc type-check + vite build -> dist/
```

## Notes

- All data is seeded in memory on startup (`backend/.../service/MockDataStore.java`); restarting the backend resets it.
- "Budget vs Actual" compares each category's budgeted (expected) payout against actual paid amounts.
- CORS is enabled for `localhost:5173` as a fallback when not using the Vite proxy.
