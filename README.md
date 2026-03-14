# JVM Health Monitor with Prometheus & Grafana

A **production-style JVM monitoring system** built using **Spring Boot, Prometheus, and Grafana**.
The project collects JVM runtime metrics (memory, threads, CPU, GC) and visualizes them using Grafana dashboards.

This project demonstrates **backend observability and monitoring**, which is widely used in production systems.

---

# Project Overview

Modern backend applications must be **observable** to detect performance issues, memory leaks, or abnormal system behavior.

This project implements a monitoring pipeline that:

* Collects JVM metrics from a Spring Boot application
* Scrapes metrics using Prometheus
* Visualizes them using Grafana dashboards

The system allows developers to monitor:

* JVM Heap Memory Usage
* Thread Count
* CPU Usage
* Garbage Collection Activity

---

# Architecture

```
Spring Boot Application
        |
        | /actuator/prometheus
        |
     Prometheus
 (Metrics Collection)
        |
        |
      Grafana
 (Visualization Dashboard)
```

---

# Technologies Used

| Technology  | Purpose                        |
| ----------- | ------------------------------ |
| Java 21     | Backend language               |
| Spring Boot | Application framework          |
| Micrometer  | Metrics collection             |
| Prometheus  | Metrics scraping & storage     |
| Grafana     | Monitoring dashboards          |
| Docker      | Running Prometheus and Grafana |

---

# Features

* JVM Heap Memory Monitoring
* Thread Monitoring
* CPU Monitoring
* Garbage Collection Monitoring
* Prometheus metrics integration
* Grafana monitoring dashboards
* Docker-based monitoring setup

---

# Project Structure

```
jvm-health-monitor
│
├── src
│   └── main
│       └── java
│
├── monitoring
│   ├── prometheus.yml
│   └── alerts.yml
│
├── pom.xml
├── .gitignore
└── README.md
```

---

# Metrics Collected

The system collects the following JVM metrics:

| Metric                     | Description                  |
| -------------------------- | ---------------------------- |
| jvm_memory_used_bytes      | Heap memory usage            |
| jvm_threads_live_threads   | Number of active JVM threads |
| system_cpu_usage           | CPU utilization              |
| jvm_gc_pause_seconds_count | Garbage collection count     |

---

# Prometheus Setup

Prometheus scrapes metrics from the Spring Boot application using:

```
http://localhost:8080/actuator/prometheus
```

Example Prometheus configuration:

```
global:
  scrape_interval: 15s

scrape_configs:
  - job_name: 'jvm-monitor'
    metrics_path: '/actuator/prometheus'
    static_configs:
      - targets: ['host.docker.internal:8080']
```

---

# Running the Project

## Step 1 — Start the Spring Boot Application

```
mvn spring-boot:run
```

Application runs at:

```
http://localhost:8080
```

Metrics endpoint:

```
http://localhost:8080/actuator/prometheus
```

---

# Step 2 — Start Prometheus

```
docker run -d -p 9090:9090 ^
-v %cd%\monitoring\prometheus.yml:/etc/prometheus/prometheus.yml ^
prom/prometheus
```

Prometheus UI:

```
http://localhost:9090
```

---

# Step 3 — Start Grafana

```
docker run -d -p 3000:3000 grafana/grafana
```

Grafana Dashboard:

```
http://localhost:3000
```

Login credentials:

```
username: admin
password: admin
```

---

# Grafana Dashboard Metrics

The Grafana dashboard visualizes the following:

### Heap Memory Usage

```
jvm_memory_used_bytes{area="heap"}
```

### JVM Threads

```
jvm_threads_live_threads
```

### CPU Usage

```
system_cpu_usage
```

### Garbage Collection

```
jvm_gc_pause_seconds_count
```

---

# Example JVM Monitoring Dashboard

The Grafana dashboard shows live metrics such as:

* JVM Heap Usage
* CPU Utilization
* Thread Count
* GC Activity

These metrics update automatically every few seconds.

---

# Learning Outcomes

This project demonstrates:

* Backend observability
* JVM performance monitoring
* Metrics collection with Micrometer
* Prometheus monitoring setup
* Grafana dashboard creation
* Docker-based monitoring environment

---

# Future Improvements

Possible enhancements include:

* Email or Slack alerts using Alertmanager
* Kubernetes deployment
* JVM thread dump monitoring
* Memory leak detection
* Distributed tracing integration

---

# Author

Prajwal Teradal

---

# License

This project is for educational and demonstration purposes.
