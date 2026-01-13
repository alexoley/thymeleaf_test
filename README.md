# Spring Boot Thymeleaf CRUD Application

A modern, full-stack web application built with Spring Boot, Kotlin, Thymeleaf, and Tailwind CSS for managing items inventory.

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![Kotlin](https://img.shields.io/badge/Kotlin-2.2-blue)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.x-green)
![Tailwind CSS](https://img.shields.io/badge/Tailwind%20CSS-3.x-38B2AC)

## 📋 Table of Contents

- [🛠 Technologies](#-technologies)
- [📋 Prerequisites](#-prerequisites)
- [🚀 Installation](#-installation)
- [🏃 Running the Application](#-running-the-application)
- [📸 Screenshots](#-screenshots)

## 🛠 Technologies

### Backend
- **Spring Boot 4.x** - Application framework
- **Kotlin** - Programming language
- **Spring Data JPA** - Data persistence
- **Hibernate** - ORM framework
- **H2 Database** - In-memory database (can be replaced with PostgreSQL/MySQL)
- **Thymeleaf** - Server-side template engine

### Frontend
- **Tailwind CSS** - Utility-first CSS framework
- **Font Awesome** - Icon library
- **JavaScript (Vanilla)** - Client-side interactions

### Build Tools
- **Gradle (Kotlin DSL)** - Build automation
- **Kotlin Gradle Plugin** - Kotlin compilation


## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 21** or higher ([Download](https://adoptium.net/))
- **Gradle 9.x** or higher (or use included wrapper)
- **Git** ([Download](https://git-scm.com/downloads))
- **IDE** (IntelliJ IDEA recommended)

## 🚀 Installation

1. **Clone the repository**
```bash
git clone git@github.com:alexoley/thymeleaf_test.git
cd thymeleaf_test
```

2. **Build the project**
```bash
cd thymeleaf_lib
./gradlew clean build publishToMavenLocal
cd ../thymeleaf
./gradlew clean build
```

3. **Run the application**
```bash
./gradlew bootRun
```

4. **Access the application**

Open your browser and navigate to:
```
http://localhost:8080/items
```


## 📸 Screenshots

### Items List Page
![img.png](img.png)

### Add/Edit Form
![img_1.png](img_1.png)

