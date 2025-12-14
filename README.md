Phone Number Validation System

Microservice-Based Web Application

______________________________________________________________________________________
Project Description
This project is a web-based system designed to validate 6-digit phone numbers according to a set of predefined mathematical rules used in a fictional town.
The system is implemented using a microservice-oriented architecture and provides both a RESTful API and a web-based user interface.

The application allows users to:

Validate phone numbers
Register users with valid phone numbers
Store registration data in a MySQL database
View all registered users

The entire system is containerized and runs using Docker Compose.
______________________________________________________________________________________
Validation Rules
A phone number is considered valid if all of the following conditions are satisfied:
The number must contain exactly 6 digits
It must contain at least one non-zero digit
The sum of the first three digits equals the sum of the last three digits
  a1 + a2 + a3 = a4 + a5 + a6
The sum of digits in odd positions equals the sum of digits in even positions
  a1 + a3 + a5 = a2 + a4 + a6.
  Example of a valid number (054153).
______________________________________________________________________________________
Features
6-digit phone number validation
Mathematical rule enforcement
REST API built with Spring Boot
User registration with database persistence
Duplicate phone number prevention
User listing functionality
Web-based frontend interface
MySQL database integration
Fully containerized using Docker Compose
______________________________________________________________________________________
Technologies Used
Java 17
Spring Boot 3
Spring Data JPA
MySQL 8
HTML / CSS / JavaScript
Docker & Docker Compose
Nginx (Frontend server)

______________________________________________________________________________________
Project Structure

MICROSERVICES_PROJECT
│
├── backend
│   ├── src/main/java/com/example/phone
│   │   ├── controller        → REST Controllers
│   │   ├── entity            → JPA Entities
│   │   ├── repository        → Database Repositories
│   │   ├── service           → Business Logic
│   │   └── PhoneApiApplication.java
│   ├── resources
│   │   └── application.properties
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend
│   ├── index.html
│   └── styles.css
│
├── docker-compose.yml

______________________________________________________________________________________
REST API Endpoints
Validate Phone Number

POST
/api/phone/validate

Request Body:
{
  "number": "054153"
}

Response:
{
  "number": "054153",
  "valid": true
}

Register a User

POST
/api/registration

Request Body:
{
  "name": "Ali Ahmed",
  "email": "ali@email.com",
  "phone": "054153"
}

Success Response:
{
  "status": "accepted",
  "data": {
    "id": 1,
    "name": "Ali Ahmed",
    "email": "ali@email.com",
    "phone": "054153"
  }
}

Get All Registered Users
Get
/api/registration/all

______________________________________________________________________________________

Database Information
Database Name: phone_db
Database Type: MySQL
Table: registration
Phone number field is unique
Tables are created automatically using JPA (ddl-auto=update)

______________________________________________________________________________________

Running the Project

Requirements
Docker
Docker Compose

Steps
Open a terminal in the project root directory
Run the following command: docker compose up --build
Wait until all containers are running

Access URLs
Frontend UI: localhost:3000
Backend API: localhost:8080
MySQL Database: localhost:3307

______________________________________________________________________________________

Application Workflow
User enters name, email, and phone number through the web interface
Frontend sends a request to the backend REST API
Backend validates the phone number
If valid, user data is stored in the database
Registered users can be retrieved and displayed
______________________________________________________________________________________

Notes
Invalid phone numbers are rejected
Duplicate phone numbers are not allowed
All communication is handled via REST API
The project is modular and easily extensible

Student Information

Student Name:..
University: Konya Technical University
Faculty: Engineering and Natural Sciences
Department: Software Engineering
Course: Web Technologies