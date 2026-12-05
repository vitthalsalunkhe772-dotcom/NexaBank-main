# GitHub Actions — CI/CD Pipelines

## Workflows

| Workflow | File | Triggers | What it does |
|---|---|---|---|
| CI Build & Test | `ci.yml` | Push to main/develop, PRs | Builds all 23 services, runs tests, builds Docker images, integration tests |
| CD Deploy | `cd.yml` | Push to main | Deploys to your server via SSH |
| PR Check | `pr-check.yml` | Every pull request | Validates POMs, checks compilation, verifies Dockerfiles |
| Docker Publish | `docker-publish.yml` | Push to main / version tags | Builds and pushes all images to Docker Hub |

## Required GitHub Secrets

Go to: GitHub repo → Settings → Secrets and variables → Actions

| Secret | Used in | Value |
|---|---|---|
| `SERVER_HOST` | cd.yml | Your server IP address |
| `SERVER_USER` | cd.yml | `ubuntu` |
| `SERVER_SSH_KEY` | cd.yml | Contents of your `~/.ssh/id_rsa` private key |
| `DOCKERHUB_USERNAME` | docker-publish.yml | Your Docker Hub username |
| `DOCKERHUB_TOKEN` | docker-publish.yml | Docker Hub access token |

## Pipeline Flow

```
Push to main
    │
    ├── CI (ci.yml)
    │   ├── Detect changed services
    │   ├── Build 23 services in parallel (Java 21 + Maven)
    │   ├── Run unit tests
    │   ├── Build Docker images
    │   └── Integration test (auth + account + postgres)
    │
    ├── CD (cd.yml)
    │   ├── Build all services
    │   ├── SSH into server
    │   ├── git pull latest code
    │   ├── docker-compose up --build
    │   └── Health check all services
    │
    └── Docker Publish (docker-publish.yml)
        ├── Build each service image
        └── Push to Docker Hub (23 images)

Pull Request → PR Check (pr-check.yml)
    ├── Validate all pom.xml files
    ├── Check compilation
    └── Verify all Dockerfiles exist
```

## How to use without a server (free)

The CI pipeline runs completely free on GitHub's servers.
You only need the CD pipeline if you have a server.

For local testing, CI runs on every push and tells you
if all 23 services build and compile correctly.
