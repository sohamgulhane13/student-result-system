# 🎓 Student Result Management System – Spring Boot API

A cloud-based **REST API** built using **Spring Boot (Java 17)** to manage student academic records, supporting CRUD operations and CSV export.  
This project is deployed and tested on **Replit Cloud Environment** and version-controlled via **GitHub**.

---

## 🚀 Features

- ➕ Add new student records (POST)
- 📄 Retrieve all students or get by ID (GET)
- ❌ Delete student records (DELETE)
- 📤 Export results to CSV format
- ⚡ Uses in-memory data storage (no database setup required)
- 🌐 Cloud deployed & runnable without local installation
- 🔧 Built using Java 17, Maven, Spring Boot

---

## 🛠 Tech Stack

| Component | Technology |
|-----------|-----------|
| Backend Framework | Spring Boot |
| Language | Java 17 |
| Build Tool | Maven |
| Cloud IDE | Replit |
| Dependencies | Spring Web, OpenCSV |
| Version Control | Git + GitHub |

---

## 📌 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/students` | Create new student |
| `GET` | `/api/students` | Get all students |
| `GET` | `/api/students/{id}` | Get student by ID |
| `DELETE` | `/api/students/{id}` | Delete student |
| `GET` | `/api/students/export` | Export CSV file |

---

## 📦 Sample Request (Create Student)

```bash
curl -X POST http://localhost:8080/api/students \
-H "Content-Type: application/json" \
-d '{
  "roll": "R101",
  "name": "Soham Gulhane",
  "clazz": "BE-AIDS",
  "year": 2025,
  "marksTotal": 100,
  "marksObtained": 88
}'
