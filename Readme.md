# FF Football Stats Website

This project is built for the **FF Football Federation** tournament stats display.  
It has **two parts**:
1. **Backend** (Spring Boot REST API)
2. **Frontend** (Spring Boot + Thymeleaf UI)

---

## 📌 How It Works
- The **backend** exposes `/getMatchStats?matchId=<id>` returning match stats in JSON.
- The **frontend** calls this API and displays the stats in a clean HTML table.

---

## 🛠 Requirements
- Java 17+
- Maven 3.x
- Any IDE (IntelliJ IDEA, Eclipse, VS Code)

---

## 🚀 Run Instructions

### 1️⃣ Run Backend
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
### Setup Database properties in Application Properties 
```bash
spring.datasource.url=
spring.datasource.username=
spring.datasource.password=
```
### Backend will start at:
```bash
http://localhost:8080/getMatchStats?matchId=1
```
### 2️⃣ Run Frontend
```bash
cd frontend
mvn clean install
mvn spring-boot:run
```
### Add BackEnd URL in FrontendController
```bash
String BackEnd=""
```

### Frontend will start at:
```bash
http://localhost:8081/
```


