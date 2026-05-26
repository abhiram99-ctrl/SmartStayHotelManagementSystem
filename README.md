# 🏨 SmartStay Hotel Management System

## 📌 Project Overview

SmartStay Hotel Management System is a console-based enterprise Java application developed to automate hotel operations such as customer registration, room booking, food ordering, payments, service requests, and hotel administration.

The project is built using Java, Hibernate ORM, MySQL, Maven, JDBC, and JavaMail API following layered architecture principles.

---

# 🚀 Features

## 👤 Customer Features
- Customer Registration
- Customer Login
- Room Suggestions Based On Budget
- Room Booking
- Food Ordering
- Payment Management
- View Bookings
- Cancel Booking
- Room Service Requests
- Feedback System
- Email Notifications

---

## 🧑‍💼 Receptionist Features
- Receptionist Login
- View Rooms
- View Bookings
- Cancel Customer Bookings
- View Customer Service Requests

---

## 👨‍💻 Admin Features
- Admin Login
- View All Users
- Monitor Hotel Operations
- Manage Rooms
- View Feedbacks
- View Service Requests

---

# 🛠 Technologies Used

- Java
- Hibernate ORM
- MySQL
- JDBC
- Maven
- JavaMail API
- Git & GitHub

---

# 🗂 Project Architecture

Menu Layer
↓
Controller Layer
↓
Service Layer
↓
DAO Layer
↓
Hibernate ORM
↓
MySQL Database

---

# 📦 Packages Used

## main
Starts the application.

## menu
Handles console-based user interaction.

## controller
Controls request flow between menu and service layer.

## service
Contains business logic.

## DAO
Handles database operations.

## entity
Maps Java classes with database tables using Hibernate.

## config
Contains Hibernate configuration files.

---

# 📧 Email Functionality

JavaMail API is used to send:
- Booking Confirmation Emails
- Food Bill Emails

using Gmail SMTP server.

---

# ✅ Validations Implemented

- Duplicate Room Booking Prevention
- Room Availability Check
- Invalid Booking Cancellation Prevention
- Customer Input Validation
- Duplicate Room Number Prevention

---

# 🗄 Database Tables

- users
- rooms
- bookings
- payments
- feedback
- service_requests
- food_items

---

# 🔐 Login Credentials

## 👨‍💻 Admin Login

Email:
admin@smartstay.com

Password:
admin123

---

## 🧑‍💼 Receptionist Login

Email:
reception@smartstay.com

Password:
reception123

---

# ▶️ How To Run

1. Clone Repository
2. Open Project In IntelliJ IDEA
3. Configure MySQL Database
4. Update Hibernate Configuration
5. Run HotelManagementApp.java

---

# 📌 Project Highlights

- Enterprise Java Architecture
- Hibernate ORM Integration
- MySQL Database Connectivity
- JavaMail API Integration
- Real-Time Booking Validation
- Role-Based Access System

---

# 👨‍💻 Developed By

Ramesh Kumar SK
