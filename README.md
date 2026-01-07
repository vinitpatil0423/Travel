# 🌍 Travel Planning & Booking Backend Application

A **Spring Boot backend application** that allows users to **register, authenticate securely, and plan trips** by providing their source and destination.  
The system returns **all available travel options** (trains, buses, flights), **route details**, **stay/hotel information**, and **public reviews**, helping users make informed travel decisions.

This project is designed with **real-world scalability in mind** and can be easily integrated with **third-party travel APIs** in the future.

---

## ✨ Features

- 🔐 **JWT-based Authentication & Authorization**
- 👤 User Registration & Login
- 🧳 Trip Creation (Source → Destination)
- 🚆 View Available Travel Options  
  - Train / Bus / Flight details  
  - Route information  
  - Timings & pricing (extensible)
- 🏨 Hotel & Stay Information (future integration ready)
- ⭐ Public Reviews (extensible)
- 🛡️ Protected APIs using Spring Security
- 📦 RESTful API Architecture

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- MySQL
- REST APIs
- Postman (API Testing)

---

## 🧱 Project Architecture

com.example.Travel
│
├── controller → REST Controllers
├── model → JPA Entities
├── repository → Database Repositories
├── dto → Request/Response DTOs
├── config → Security Configuration
├── filter → JWT Authentication Filter
├── util → JWT Utility
└── application → Main Spring Boot Application


Author
Vinit Patil
Backend Developer | Java | Spring Boot
