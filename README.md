# Student API - DevOps Monitoring Project

This project is a simple **Spring Boot REST API** built as part of my **DevOps learning journey**.

The goal is to progressively build a modern backend architecture including **containerization, monitoring, and observability**.


## Architecture

The application is composed of the following components:

Spring Boot API  
     
MySQL Database  
  
Docker Compose  
  
Prometheus  
  
Grafana Dashboard  


## Tech Stack

- **Spring Boot** – REST API
- **MySQL** – Database
- **Docker & Docker Compose** – Containerization
- **Prometheus** – Metrics collection
- **Grafana** – Monitoring dashboards

## Monitoring

The application exposes metrics using **Spring Boot Actuator**.

Prometheus scrapes the metrics from:

```

/actuator/prometheus

```

Grafana is used to visualize the collected metrics.

Examples of monitored metrics:

- JVM memory usage
- HTTP request metrics
- Application health
- System metrics

## Project Structure

```

studentapi-devops
│
├── docker
│ ├── docker-compose.yml
│ └── Dockerfile
│
├── src
│ └── main
│ └── java
│
├── monitoring
│ └── prometheus.yml
│
└── README.md

```

---

## Running the Project

Clone the repository:

```

git clone https://github.com/alaminediassy/restful-student-api-devops

```

Run the application stack:

```

docker compose -f docker/docker-compose.yml up -d

```

Services available:

| Service | URL |
|------|------|
| API | http://localhost:8080 |
| Prometheus | http://localhost:9090 |
| Grafana | http://localhost:3000 |


## Example Dashboard

The monitoring stack allows visualizing:

- JVM memory usage
- HTTP request rate
- Application status

## Future Improvements

This project will continue to evolve with:

- CI/CD with **GitHub Actions**
- Deployment on **AWS**
- Infrastructure as Code with **Terraform**

The objective is to progressively build a **complete DevOps project** from development to cloud deployment.