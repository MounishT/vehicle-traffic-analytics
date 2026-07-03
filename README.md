# Vehicle Traffic Analytics Platform

Enterprise AI-powered Smart Vehicle Monitoring & Traffic Analytics Platform.

## Tech Stack

| Layer | Technology |
|-------|-----------|
| **Frontend** | React 19, TypeScript, Vite, Tailwind CSS, Material UI, Recharts, TanStack Query, Socket.IO |
| **Backend** | Spring Boot 3.5+, Java 21, Spring Security, JWT, JPA, Flyway, MapStruct |
| **AI Service** | Python FastAPI, YOLOv8, OpenCV, EasyOCR, DeepSORT |
| **Database** | PostgreSQL 16 |
| **Monitoring** | Prometheus, Grafana, Spring Actuator |
| **Container** | Docker, Docker Compose |
| **CI/CD** | GitHub Actions |

## Quick Start

### Prerequisites
- Docker & Docker Compose
- Java 21+ (for local dev)
- Node.js 20+ (for local dev)
- Python 3.11+ (for local dev)

### Using Docker (Recommended)

```bash
# Clone & navigate
cd vehicle-traffic-analytics

# Start all services
docker-compose -f docker/docker-compose.yml up -d

# Start monitoring stack (optional)
docker-compose -f docker/docker-compose.monitoring.yml up -d
```

### Local Development

**Backend:**
```bash
cd backend
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

**Frontend:**
```bash
cd frontend
npm install
npm run dev
```

**AI Service:**
```bash
cd ai-service
pip install -r requirements.txt
uvicorn app.main:app --reload
```

## Default Credentials

| Role | Username | Password |
|------|----------|----------|
| Admin | admin | admin123 |
| Supervisor | supervisor | supervisor123 |
| Traffic Officer | officer | officer123 |
| Viewer | viewer | viewer123 |

## Architecture

```
Frontend (React 19) ──── HTTP/WS ──── Backend (Spring Boot) ──── REST ──── AI Service (FastAPI)
                                           │
                                        PostgreSQL
                                           │
                                    Flyway Migrations
                                           │
                                    Prometheus + Grafana
```

## API Documentation

Once running:
- **Swagger UI:** http://localhost:8080/api/swagger-ui.html
- **API Docs:** http://localhost:8080/api/api-docs
- **Actuator:** http://localhost:8080/api/management/health

## Project Structure

```
vehicle-traffic-analytics/
├── frontend/          # React 19 SPA
├── backend/           # Spring Boot API
├── ai-service/        # Python AI Service
├── docker/            # Docker Compose & configs
├── .github/           # GitHub Actions CI/CD
└── docs/              # Documentation
```

## Features

- Real-time vehicle detection & tracking using YOLOv8
- License plate recognition (OCR)
- Speed detection with overspeed alerts
- Vehicle brand & model recognition
- Passenger detection & occupancy analytics
- Live camera monitoring (USB/IP/RTSP)
- Interactive dashboard with Recharts
- RBAC with JWT authentication
- Report generation (PDF/Excel/CSV)
- WebSocket real-time notifications
- Prometheus & Grafana monitoring
- Comprehensive audit logging
