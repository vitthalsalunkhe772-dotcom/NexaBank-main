# Banking Microservices — Enterprise Stack

## Complete Tech Stack
| Layer          | Technology                          |
|----------------|-------------------------------------|
| Backend        | 23 Spring Boot microservices        |
| Language       | Java 21                             |
| Database       | PostgreSQL 16                       |
| Cache          | Redis 7 (OTP + JWT blacklist)       |
| Messaging      | Apache Kafka (event-driven)         |
| Monitoring     | Prometheus + Grafana                |
| Gateway        | Spring Cloud Gateway                |
| Container      | Docker + Docker Compose             |
| IaC            | Terraform (AWS EC2 free tier)       |
| CI/CD          | Jenkins (automated pipeline)        |

## Local Development
```bash
cd "bank management"
docker-compose up --build
```

## Cloud Deployment
```bash
# 1. Provision AWS server
cd terraform
terraform init && terraform apply

# 2. SSH into server
ssh -i ~/.ssh/id_rsa ubuntu@$(terraform output -raw server_public_ip)

# 3. Clone and run
git clone YOUR_REPO
cd YOUR_REPO && docker-compose up -d

# 4. Start Jenkins
cd jenkins && docker-compose -f docker-compose.jenkins.yml up -d
```

## Service URLs (local)
| Service     | URL                       |
|-------------|---------------------------|
| API Gateway | http://localhost:8083     |
| Grafana     | http://localhost:3000     |
| Prometheus  | http://localhost:9090     |
| Jenkins     | http://localhost:8080     |

## Grafana Setup
1. Open http://localhost:3000 (admin/admin)
2. Add data source → Prometheus → URL: http://prometheus:9090
3. Import dashboard ID 4701 for JVM metrics

## Kafka Topics
| Topic              | Producer    | Consumers           |
|--------------------|-------------|---------------------|
| transaction-events | transaction | notification, audit |
| payment-events     | payment     | notification, audit |

## Project Structure
```
bank management/
├── account/          # Port 8081
├── auth/             # Port 8080
├── transaction/      # Port 8082
├── ... (23 services total)
├── api-gateway/      # Port 8083
├── terraform/        # AWS infrastructure
├── jenkins/          # CI/CD pipeline
├── docker-compose.yml
├── prometheus.yml
├── Jenkinsfile
└── README.md
```
