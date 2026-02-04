# 🤖 Google Agent Development Kit (ADK) – Java Learning Repository

![Java](https://img.shields.io/badge/java-17%2B-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/maven-%23C71A36.svg?style=for-the-badge&logo=apachemaven&logoColor=white)
![Spring Boot](https://img.shields.io/badge/spring%20boot-%236DB33F.svg?style=for-the-badge&logo=springboot&logoColor=white)
![AI](https://img.shields.io/badge/AI-Agents-blue?style=for-the-badge)

> **🚧 PROJECT STATUS: ONGOING / LEARNING IN PROGRESS 🚧**  
>
> Core agent examples and multi-tool integrations are functional.  
> This repository is actively maintained and continuously updated as new ADK concepts are learned, tested, and improved.

---

## 📋 Overview

This repository documents my journey of learning and experimenting with **Google Agent Development Kit (ADK)** using Java and Spring Boot.

It focuses on building intelligent agents that can reason, interact with tools, and respond to user queries using structured workflows and services.

The project includes both **single-agent** and **multi-tool / multi-agent** examples.

---

## ✨ Features

### ✅ Implemented

- Basic ADK agent setup
- Time-based and utility agents
- Multi-tool agent integration
- Spring Boot–based project structure
- Maven build system
- Environment configuration support

### 🚀 In Progress

- Advanced agent reasoning
- Tool chaining workflows
- Context and memory handling
- Real-world use case examples
- Cloud deployment setup

---

## 🛠️ Tech Stack

### Backend

- **Language:** Java 17+
- **Framework:** Spring Boot
- **Build Tool:** Maven (Wrapper Included)
- **AI Framework:** Google Agent Development Kit (ADK)
- **Configuration:** application.properties

### Development Tools

- Git & GitHub
- IntelliJ IDEA / VS Code
- Maven Wrapper (`mvnw`)

---

## 📂 Project Structure

```text
ADK/
├── README.md
│
├── adk/                     # Single Agent Project
│   ├── src/main/java/com/adk/
│   │   ├── AdkApplication.java
│   │   └── agent/HelloTimeAgent.java
│   └── pom.xml
│
├── agents.multitool/        # Multi-Tool Agent Project
│   ├── src/main/java/com/agents/multitool/
│   │   ├── Application.java
│   │   ├── agent/MultiToolAgent.java
│   │   └── service/
│   │       ├── TimeService.java
│   │       └── WeatherService.java
│   └── pom.xml
│
└── docs/ (planned)
````

> The structure may evolve as new examples and experiments are added.

---

## ⚙️ Prerequisites

Before running this project, ensure you have:

* Java 17 or higher
* Git
* Internet access for dependencies
* (Optional) Google Cloud credentials for ADK features

---

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/ajmerianas03/adk.git
cd ADK
```

---

### 2. Run Single-Agent Project

```bash
cd adk
./mvnw spring-boot:run
```

Application will start on:

```
http://localhost:8080
```

---

### 3. Run Multi-Tool Agent Project

```bash
cd agents.multitool
./mvnw spring-boot:run
```

---

## 🧪 Examples Included

* **HelloTimeAgent** – Basic time-based agent
* **MultiToolAgent** – Uses multiple services (time, weather)
* Service-layer integration
* Prompt-driven agent responses

More examples will be added as learning progresses 🚧

---

## 📘 Reference Files

This repository includes previously available reference configurations and examples:

* `pom.xml` — Maven dependency management
* `mvnw` / `mvnw.cmd` — Maven wrapper
* `application.properties` — Environment configuration
* `HELP.md` — Project help notes

These files serve as learning and deployment references.

---

## 📚 Learning Resources

* Google ADK Documentation
* Google Cloud AI Docs
* Java Official Documentation
* Spring Boot Reference Guide

(Links will be added gradually.)

---

## 🛠️ Notes

* This is a **learning repository**, not production-ready software.
* Code structure may change frequently.
* Experiments and refactoring are part of the learning process 🙂

---

## 📌 Future Plans

* Multi-agent collaboration examples
* Persistent memory support
* Tool orchestration pipelines
* API-based agent integration
* Production deployment templates

---

## 🤝 Contributing

This repository is mainly for personal learning.

However, suggestions, improvements, and discussions are welcome via Issues and Pull Requests.

---

## 📄 License

This project is licensed under the MIT License.

---

*Maintained by **ANAS AJMERI***
