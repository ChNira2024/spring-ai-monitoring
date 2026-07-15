# 🚀 Spring Boot Monitoring with Actuator, Prometheus & Grafana

A production-ready Spring Boot monitoring project that demonstrates how to monitor application health, JVM metrics, HTTP requests, CPU usage, memory usage, and response times using **Spring Boot Actuator**, **Micrometer**, **Prometheus**, and **Grafana**.

## 📌 Features

- Spring Boot REST APIs
- Spring Boot Actuator
- Micrometer Metrics
- Prometheus Integration
- Grafana Dashboard
- Docker Compose
- Production-ready Monitoring Setup

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Boot Actuator
- Micrometer
- Prometheus
- Grafana
- Docker
- Docker Compose
- Maven

---

## 📂 Project Structure

```
spring-ai-monitoring
│── src
│── docker-compose.yml
│── prometheus.yml
│── pom.xml
│── README.md
```

---

## 📡 REST APIs

### User API

```http
GET /api/v1/user
```

Response

```json
{
  "id":101,
  "name":"Niranjan",
  "city":"Hyd"
}
```

---

### AI API

```http
POST /api/v1/ai/ask?query=Hello
```

Response

```json
{
  "response":"Hello! How can I help you?"
}
```

---

## 📊 Monitoring Architecture

```
               Spring Boot Application
                        │
                        ▼
              Micrometer Records Metrics
                        │
                        ▼
         Spring Boot Actuator Exposes Metrics
                        │
        /actuator/prometheus Endpoint
                        │
                        ▼
        Prometheus Scrapes Metrics Every 15s
                        │
                        ▼
      Stores Time-Series Metrics Database
                        │
                        ▼
          Grafana Visualizes Dashboards
```

---

## 📈 Metrics Monitored

- ✅ Application Health
- ✅ JVM Memory Usage
- ✅ CPU Usage
- ✅ HTTP Request Count
- ✅ API Response Time
- ✅ Request Rate
- ✅ Active Threads
- ✅ Garbage Collection
- ✅ Process Uptime

---

## ⚙️ Setup

### Clone Repository

```bash
git clone https://github.com/your-username/spring-ai-monitoring.git
```

---

### Build Project

```bash
mvn clean install
```

---

### Run Spring Boot Application

```bash
mvn spring-boot:run
```

---

### Start Prometheus & Grafana

```bash
docker compose up -d
```

---

## 🌐 Access URLs

### Spring Boot

```
http://localhost:2321
```

### Actuator

```
http://localhost:2321/actuator
```

### Prometheus Metrics

```
http://localhost:2321/actuator/prometheus
```

### Prometheus UI

```
http://localhost:9090
```

### Grafana

```
http://localhost:3000
```

Default Login

```
Username : admin
Password : admin
```

---

## 📊 Sample PromQL Queries

### Total HTTP Requests

```promql
sum(http_server_requests_seconds_count)
```

### Requests by HTTP Method

```promql
sum(http_server_requests_seconds_count) by (method)
```

### Requests by Endpoint

```promql
sum(http_server_requests_seconds_count) by (uri)
```

### Requests by Status

```promql
sum(http_server_requests_seconds_count) by (status)
```

### Requests Per Second

```promql
sum(rate(http_server_requests_seconds_count[1m])) by (method)
```

### Average Response Time

```promql
rate(http_server_requests_seconds_sum[1m])
/
rate(http_server_requests_seconds_count[1m])
```

---

## 📷 Screenshots

Add screenshots of:

- Spring Boot Actuator
- Prometheus Targets
- Prometheus Metrics
- Grafana Dashboard
- Docker Containers

Example folder:

```
spring-ai-monitoring-screenshots/
```

---

## 🎯 Learning Outcomes

- Understanding Spring Boot Actuator
- Working with Micrometer Metrics
- Configuring Prometheus
- Building Grafana Dashboards
- Monitoring Spring Boot Applications
- Docker Compose for Monitoring Stack
- Production-ready Observability

---

## 🤝 Contributing

Contributions are welcome! Feel free to fork the repository, create a feature branch, and submit a pull request.

---

## ⭐ Support

If you found this project helpful, please consider giving it a ⭐ on GitHub.

---

## 👨‍💻 Author

**Niranjana Charty**

Java Backend Developer | Spring Boot | Microservices | Spring AI | Docker | Kubernetes
