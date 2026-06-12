# Smart QR Manager API

A secure and scalable backend system built with Spring Boot that provides user authentication, JWT-based authorization, and QR code generation with image download capability.

---

## 🚀 Overview

Smart QR Manager is a backend REST API that allows users to register, authenticate, and generate QR codes tied to their account. Each user can create QR entries, retrieve their QR history, and generate downloadable QR images using ZXing.

The system is secured using JWT authentication and Spring Security filters.

---

## 🛠 Tech Stack

Java 21, Spring Boot, Spring Security, JWT (io.jsonwebtoken), Spring Data JPA, H2 Database, ZXing, Maven

---

## 🔐 Authentication Flow

- User registers with username, email, and password  
- Password is encrypted using BCrypt  
- User logs in with credentials  
- JWT token is returned  
- Token is used in `Authorization: Bearer <token>` header  
- All protected APIs require valid token  

---

## 📡 API Endpoints

### 🔑 AUTH

POST /auth/register  
Request:
{
  "username": "testuser",
  "email": "test@gmail.com",
  "password": "1234"
}

---

POST /auth/login  
Request:
{
  "username": "testuser",
  "password": "1234"
}

Response:
JWT token string

---

## 📦 QR CODE APIs (JWT REQUIRED)

POST /qr/create  
Header:
Authorization: Bearer <token>  

Body (raw text):
Hello QR

---

GET /qr/my  
Header:
Authorization: Bearer <token>  

Response:
[
  {
    "id": 1,
    "data": "Hello QR",
    "createdAt": "2026-06-12T12:00:00",
    "qrImageUrl": "http://localhost:8080/qr/image/generate?text=Hello QR"
  }
]

---

## 🖼 QR IMAGE APIs

GET /qr/image/generate?text=HelloWorld  
→ Returns QR image (PNG in browser)

GET /qr/image/download?text=HelloWorld  
→ Downloads QR image as file

---

## 🔒 SECURITY

- JWT authentication
- Spring Security filter chain
- Stateless session handling
- Public endpoints:
  - /auth/**
  - /qr/image/**

All other endpoints are protected.

---

## 📂 PROJECT STRUCTURE

com.ahnaf.smartqrmanager  
├── config  
├── controller  
├── dto  
├── entity  
├── repository  
├── security  
├── service  

---

## ▶ HOW TO RUN

mvn spring-boot:run

App runs on:
http://localhost:8080

---

## 📌 FEATURES

- User registration and login  
- JWT authentication system  
- Password encryption (BCrypt)  
- QR code generation (ZXing)  
- QR image generation and download  
- User-specific QR history  
- Clean DTO-based responses  

---

## 📜 LICENSE

This project is for learning and portfolio purposes.