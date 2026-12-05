<div align="center">

# 🏦 NexaBank — Enterprise Banking Backend

### A production-grade, event-driven microservices banking platform built with Java 21 & Spring Boot

[![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=for-the-badge&logo=postgresql)](https://www.postgresql.org/)
[![Kafka](https://img.shields.io/badge/Apache_Kafka-7.6-231F20?style=for-the-badge&logo=apachekafka)](https://kafka.apache.org/)
[![Redis](https://img.shields.io/badge/Redis-7-DC382D?style=for-the-badge&logo=redis)](https://redis.io/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker)](https://www.docker.com/)
[![Terraform](https://img.shields.io/badge/Terraform-AWS-7B42BC?style=for-the-badge&logo=terraform)](https://www.terraform.io/)

</div>

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Architecture](#-architecture)
- [Tech Stack](#-tech-stack)
- [Microservices](#-microservices)
- [API Gateway Routes](#-api-gateway-routes)
- [Event-Driven Design](#-event-driven-design)
- [Security](#-security)
- [Getting Started](#-getting-started)
- [Environment Variables](#-environment-variables)
- [CI/CD Pipeline](#-cicd-pipeline)
- [Cloud Deployment (AWS)](#-cloud-deployment-aws)
- [Monitoring](#-monitoring)
- [Project Structure](#-project-structure)

---

## 🔍 Overview

NexaBank is a **full-stack enterprise banking application** backend built as a suite of **23 independent Spring Boot microservices**. Each service owns its own domain, communicates through a Spring Cloud Gateway, and uses Apache Kafka for asynchronous event propagation. The system is fully containerized with Docker, monitored with Prometheus + Grafana, and deployable to AWS via Terraform.

Key design highlights:
- **Transactional Outbox Pattern** ensures guaranteed at-least-once Kafka delivery
- **JWT authentication** with Redis-backed token blacklisting for secure logout
- **Kafka-driven audit trail** — every financial event is automatically logged
- **Change-aware CI** — GitHub Actions only rebuilds services that actually changed

---

## 🏗 Architecture

```
                          ┌─────────────────────┐
                          │     Client / UI      │
                          └────────┬────────────┘
                                   │
                          ┌────────▼────────────┐
                          │    API Gateway       │  :8083
                          │  Spring Cloud GW     │
                          └────────┬────────────┘
                                   │ routes by path
          ┌──────────┬─────────────┼──────────────┬──────────────┐
          │          │             │              │              │
     ┌────▼───┐ ┌────▼───┐ ┌──────▼──┐  ┌───────▼─┐  ┌────────▼──┐
     │  Auth  │ │Account │ │Transact.│  │  Loan   │  │   ...20+  │
     │ :8080  │ │ :8081  │ │  :8082  │  │  :8084  │  │ services  │
     └────┬───┘ └────────┘ └──────┬──┘  └─────────┘  └───────────┘
          │                       │
     ┌────▼───┐            ┌──────▼──────┐
     │ Redis  │            │    Kafka    │
     │(tokens)│            │(event bus)  │
     └────────┘            └──────┬──────┘
                                  │
                     ┌────────────┼────────────┐
                ┌────▼───┐  ┌────▼───┐  ┌──────▼───┐
                │  Audit │  │ Notif. │  │  Fraud   │
                │ :8091  │  │ :8085  │  │  :8094   │
                └────────┘  └────────┘  └──────────┘
                          
                     ┌──────────────────────┐
                     │    PostgreSQL 16      │
                     │  (shared DB server)   │
                     └──────────────────────┘
```

---

## 🛠 Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 (LTS) |
| Framework | Spring Boot 3.x |
| API Gateway | Spring Cloud Gateway |
| Database | PostgreSQL 16 |
| Cache | Redis 7 (OTP TTL + JWT blacklist) |
| Messaging | Apache Kafka (Confluent 7.6) |
| Monitoring | Prometheus + Grafana |
| Containerization | Docker + Docker Compose |
| Infrastructure | Terraform (AWS EC2 Free Tier) |
| CI/CD | GitHub Actions + Jenkins |
| Security | Spring Security + JWT |

---

## 📦 Microservices

The backend is composed of **23 independent services**, each with its own controller, service layer, repository, entity, DTOs, JWT filter, and exception handler.

### 🔐 Core & Security Services

| Service | Port | Responsibility |
|---|---|---|
| **auth** | 8080 | User registration, login, JWT issuance, logout (Redis blacklist) |
| **otp** | 8093 | OTP generation and verification using Redis TTL |
| **kyc** | 8089 | KYC document submission, verification, rejection |
| **profile** | 8100 | User profile management (personal info, address) |

### 💰 Banking & Transactions

| Service | Port | Responsibility |
|---|---|---|
| **account** | 8081 | Bank account creation and balance management |
| **transaction** | 8082 | Fund transfers with Outbox Pattern + Kafka events |
| **payment** | 8088 | Payment initiation and refunds |
| **upi** | 8096 | UPI VPA registration and UPI transactions |
| **statement** | 8087 | Account statement generation |
| **beneficiary** | 8095 | Beneficiary (payee) management |

### 🏦 Financial Products

| Service | Port | Responsibility |
|---|---|---|
| **loan** | 8084 | Loan application, approval, and tracking |
| **deposit** | 8099 | Fixed deposit creation and management |
| **card** | 8086 | Debit/credit card issuance and PIN management |
| **insurance** | 8103 | Insurance policy purchase and claims |
| **interest** | 8092 | Interest rate configuration and calculation |
| **forex** | 8102 | Foreign exchange rates and forex transactions |

### ⚙️ Operational Services

| Service | Port | Responsibility |
|---|---|---|
| **notification** | 8085 | Kafka-driven notifications (triggered by transaction/payment events) |
| **audit** | 8091 | Auto-audit all financial events via Kafka consumers |
| **fraud** | 8094 | Fraud alert management and IP blacklisting |
| **fee** | 8098 | Fee configuration and transaction fee charging |
| **limit** | 8101 | Per-user transaction limit management |
| **report** | 8097 | Custom report generation |
| **support** | 8090 | Customer support ticket management and resolution |
| **api-gateway** | 8083 | Centralized routing for all 23 services |

---

## 🔀 API Gateway Routes

All external traffic goes through the API Gateway at `http://localhost:8083`. Routes are mapped by path prefix:

| Path Prefix | Routes To |
|---|---|
| `/auth/**` | auth-service :8080 |
| `/accounts/**` | account-service :8081 |
| `/transactions/**` | transaction-service :8082 |
| `/loans/**` | loan-service :8084 |
| `/notifications/**` | notification-service :8085 |
| `/cards/**` | card-service :8086 |
| `/statements/**` | statement-service :8087 |
| `/payments/**` | payment-service :8088 |
| `/kyc/**` | kyc-service :8089 |
| `/support/**` | support-service :8090 |
| `/audit/**` | audit-service :8091 |
| `/interest/**` | interest-service :8092 |
| `/otp/**` | otp-service :8093 |
| `/fraud/**` | fraud-service :8094 |
| `/beneficiaries/**` | beneficiary-service :8095 |
| `/upi/**` | upi-service :8096 |
| `/reports/**` | report-service :8097 |
| `/fees/**` | fee-service :8098 |
| `/deposits/**` | deposit-service :8099 |
| `/profiles/**` | profile-service :8100 |
| `/limits/**` | limit-service :8101 |
| `/forex/**` | forex-service :8102 |
| `/insurance/**` | insurance-service :8103 |

---

## 📨 Event-Driven Design

NexaBank uses a **Transactional Outbox Pattern** to guarantee reliable Kafka event delivery without distributed transaction overhead.

### How It Works

```
TransactionService.transfer()
        │
        ├── Save Transaction to DB
        ├── Save OutboxEvent to DB  ← same DB transaction
        └── Commit

OutboxPublisher (scheduled every 5s)
        │
        ├── Query PENDING OutboxEvents
        ├── Send to Kafka topic
        ├── Mark as PUBLISHED
        └── Retry up to 5 times on failure → mark FAILED
```

### Kafka Topics

| Topic | Producer | Consumers |
|---|---|---|
| `transaction-events` | transaction-service | notification-service, audit-service |
| `payment-events` | payment-service | notification-service, audit-service |

Every financial event is **automatically audited** — the audit service listens to both topics and persists a structured `AuditLog` entry for every message consumed.

---

## 🔒 Security

Every service (except the auth endpoints) is secured with JWT-based authentication:

- **Auth Service** issues a signed JWT on successful login
- **JWT Secret** is shared across all services via environment variable
- **JwtFilter** validates the token in every service independently (no auth service round-trip per request)
- **Redis blacklist** in the Auth Service stores revoked tokens on logout — Redis TTL matches token expiry
- **OTP Service** uses Redis TTL for time-bound OTP storage

### Auth Endpoints

```
POST /auth/register    → Register a new user
POST /auth/login       → Login & receive JWT token
POST /auth/logout      → Invalidate JWT (added to Redis blacklist)
```

All other service endpoints require `Authorization: Bearer <token>` header.

---

## 🚀 Getting Started

### Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/) (includes Docker Compose)
- Git

### 1. Clone the repository

```bash
git clone https://github.com/SohamB1810/NexaBank.git
cd NexaBank/backend/nexabank-backend
```

### 2. Set up environment variables

```bash
cp .env.example .env
# Edit .env and fill in your values
```

> ⚠️ **Never commit `.env` to git.** The `.gitignore` already excludes it.

### 3. Start everything with Docker Compose

```bash
docker-compose up --build
```

This spins up all 23 microservices plus PostgreSQL, Redis, Kafka, Zookeeper, Prometheus, and Grafana.

### 4. Verify the stack is running

| Service | URL |
|---|---|
| API Gateway | http://localhost:8083 |
| Grafana | http://localhost:3000 |
| Prometheus | http://localhost:9090 |
| Jenkins | http://localhost:8080 (if started separately) |

### 5. Test the auth flow

```bash
# Register
curl -X POST http://localhost:8083/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"user@nexabank.com","password":"SecurePass123"}'

# Login
curl -X POST http://localhost:8083/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@nexabank.com","password":"SecurePass123"}'
# → Returns: {"token": "eyJ..."}

# Use the token for subsequent requests
curl -X GET http://localhost:8083/accounts \
  -H "Authorization: Bearer eyJ..."
```

---

## 🔧 Environment Variables

Copy `.env.example` to `.env` and configure:

```env
# PostgreSQL
POSTGRES_DB=bankdb
POSTGRES_USER=postgres
POSTGRES_PASSWORD=your_strong_password

# Redis
REDIS_PASSWORD=

# JWT (use a long, random secret — min 32 chars)
JWT_SECRET=your_super_secret_jwt_key_here

# Grafana
GRAFANA_ADMIN_USER=admin
GRAFANA_ADMIN_PASSWORD=your_grafana_password
```

> **Important:** Do not use `$`, `#`, or `!` in `.env` values — they break shell variable parsing.

---

## 🔄 CI/CD Pipeline

### GitHub Actions (`.github/workflows/`)

The project has a **5-stage CI pipeline** that runs on every push to `main`/`develop` and every PR:

| Stage | Description |
|---|---|
| **1. Detect Changes** | Identifies which services were modified (only those services are rebuilt — saves time) |
| **2. Build & Test** | Runs `mvn clean package` + `mvn test` for all 23 services in parallel using a matrix strategy |
| **3. Build API Gateway** | Builds the gateway separately |
| **4. Build Docker Images** | Assembles all Docker images with `docker-compose build --parallel` |
| **5. Integration Test** | Spins up `postgres`, `redis`, `auth`, and `account`, then runs live `curl` health checks |

Additional workflows:
- **`cd.yml`** — Continuous deployment on merge to `main`
- **`docker-publish.yml`** — Publishes Docker images to registry
- **`pr-check.yml`** — Lightweight checks on pull requests

### Jenkins (Self-hosted)

For teams preferring Jenkins, a `Jenkinsfile` and `jenkins/docker-compose.jenkins.yml` are included.

```bash
# Start Jenkins
cd jenkins
docker-compose -f docker-compose.jenkins.yml up -d
# → Jenkins available at http://localhost:8080
```

---

## ☁️ Cloud Deployment (AWS)

The `terraform/` directory provisions a **free-tier AWS EC2** instance with all required infrastructure.

### What Terraform Creates

- VPC with a public subnet
- EC2 `t2.micro` instance (Ubuntu 22.04, AWS Free Tier)
- Security group with all required ports open
- Elastic IP (static public IP)
- Auto-installs Docker and Docker Compose on boot

### Deploy in 4 Steps

```bash
# 1. Configure AWS credentials
aws configure

# 2. Initialize & provision infrastructure
cd terraform
cp terraform.tfvars.example terraform.tfvars
terraform init
terraform apply   # type 'yes' to confirm

# 3. Get your server's public IP
terraform output server_public_ip

# 4. SSH in and deploy
ssh -i ~/.ssh/id_rsa ubuntu@$(terraform output -raw server_public_ip)
git clone https://github.com/SohamB1810/NexaBank.git
cd NexaBank/backend/nexabank-backend
docker-compose up -d
```

### Tear Down (Avoid AWS Charges)

```bash
terraform destroy
```

---

## 📊 Monitoring

NexaBank ships with Prometheus + Grafana pre-configured for JVM and service metrics.

### Grafana Setup

1. Open http://localhost:3000 and log in (`admin` / `admin`)
2. Go to **Configuration → Data Sources → Add data source**
3. Select **Prometheus** and set URL to `http://prometheus:9090`
4. Click **Save & Test**
5. Go to **Dashboards → Import** → use dashboard ID `4701` for JVM metrics

### What's Monitored

- JVM heap and GC metrics (per service)
- HTTP request rates and latencies
- Kafka consumer lag
- PostgreSQL connection pool health

---

## 📁 Project Structure

```
nexabank-backend/
├── account/              # Account service (Port 8081)
├── auth/                 # Auth service (Port 8080)
├── audit/                # Audit service (Port 8091)
├── beneficiary/          # Beneficiary service (Port 8095)
├── card/                 # Card service (Port 8086)
├── deposit/              # Deposit service (Port 8099)
├── fee/                  # Fee service (Port 8098)
├── forex/                # Forex service (Port 8102)
├── fraud/                # Fraud service (Port 8094)
├── insurance/            # Insurance service (Port 8103)
├── interest/             # Interest service (Port 8092)
├── kyc/                  # KYC service (Port 8089)
├── limit/                # Limit service (Port 8101)
├── loan/                 # Loan service (Port 8084)
├── notification/         # Notification service (Port 8085)
├── otp/                  # OTP service (Port 8093)
├── payment/              # Payment service (Port 8088)
├── profile/              # Profile service (Port 8100)
├── report/               # Report service (Port 8097)
├── statement/            # Statement service (Port 8087)
├── support/              # Support service (Port 8090)
├── transaction/          # Transaction service (Port 8082)
├── upi/                  # UPI service (Port 8096)
├── api-gateway/          # Spring Cloud Gateway (Port 8083)
│
├── terraform/            # AWS infrastructure as code
├── jenkins/              # Jenkins CI setup
├── .github/workflows/    # GitHub Actions CI/CD
├── docker-compose.yml    # Full stack orchestration
├── prometheus.yml        # Prometheus scrape config
├── Jenkinsfile           # Jenkins pipeline definition
└── .env.example          # Environment variable template
```

Each microservice follows a consistent internal structure:

```
<service>/
├── src/main/java/<service>_service/<service>/
│   ├── <Service>Application.java     # Entry point
│   ├── config/
│   │   ├── JwtFilter.java            # JWT validation filter
│   │   ├── JwtUtil.java              # Token parsing utilities
│   │   └── SecurityConfig.java       # Spring Security config
│   ├── controller/                   # REST controllers
│   ├── service/                      # Business logic
│   ├── repository/                   # JPA repositories
│   ├── entity/                       # JPA entities
│   ├── dto/                          # Request/Response DTOs
│   └── exception/                    # Global exception handler
├── src/main/resources/application.yml
├── Dockerfile
└── pom.xml
```

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m 'Add your feature'`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a Pull Request to `develop`

---

## 📄 License

This project is licensed under the MIT License.

---

<div align="center">
Made with ☕ and Spring Boot by <a href="https://github.com/SohamB1810">SohamB1810</a>
</div>
