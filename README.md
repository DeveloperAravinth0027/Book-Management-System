
# Project Title

Book Management System


Developed a Book Management System using Java, Spring Boot, and SQL to efficiently manage library/bookstore operations. Implemented features for adding, editing, deleting, and viewing books, with a clean and user-friendly interface. Incorporated database connectivity to store book details securely and search functionality to quickly find specific books. Focused on maintaining data integrity and providing smooth CRUD operations for seamless management.

Key Features:

Add, edit, delete, and view book details

Search and filter books by title, author, or category

Responsive and intuitive user interface

Secure database integration with SQL

Real-time updates on book inventory

Technologies Used: Java, Spring Boot, HTML, CSS, JavaScript, SQL<img width="960" height="446" alt="Home" src="https://github.com/user-attachments/assets/2d6ad444-758b-4ddf-a608-1116079d0e48" />

<img width="946" height="401" alt="Loginn" src="https://github.com/user-attachments/assets/3256f570-8080-4703-8028-29958fdfd4f4" />



<img width="956" height="419" alt="CreateAcc" src="https://github.com/user-attachments/assets/92ddea8c-1db3-42ff-84a7-3f934f5fce27" />

<img width="946" height="445" alt="Home" src="https://github.com/user-attachments/assets/711946ef-3a44-43dd-b0ac-cd18f80f9621" />


<img width="910" height="416" alt="AvailableBooks" src="https://github.com/user-attachments/assets/f748a011-651c-486e-aec5-4f1e76d0532b" />

<img width="333" height="133" alt="EditeBook" src="https://github.com/user-attachments/assets/63378e21-0ee7-422b-a6fd-3de9624789f9" />

<img width="937" height="294" alt="SavedBooks" src="https://github.com/user-attachments/assets/1334dba4-edd9-4f38-958c-b48f4e582d16" />

<img width="941" height="344" alt="BooksDetails" src="https://github.com/user-attachments/assets/91f0313f-1af4-471d-ad08-ebbfdd597e65" />

<img width="884" height="398" alt="NewBookRegister" src="https://github.com/user-attachments/assets/6860e553-3440-4c02-8fa5-68d04a6e866c" />

<img width="195" height="75" alt="LogOut" src="https://github.com/user-attachments/assets/7c64bf56-7d39-439e-95c3-12130411971d" />

<img width="960" height="446" alt="Home" src="https://github.com/user-attachments/assets/6b91625c-9194-4749-a538-f1781b09c630" />


## Features
1. Project Overview

Brief introduction of the system

Purpose and goals (e.g., streamline book management, improve efficiency)

2. Features / Functionality

Add new books

Edit/update existing books

Delete books

View book details

Search and filter books

3. Technology Stack

Backend: Java, Spring Boot

Database: SQL

Frontend: HTML, CSS, JavaScript

4. User Interface / UX

Responsive design

Easy-to-use forms and tables

Interactive buttons and icons

5. Database Management

CRUD operations

Secure storage of book records

Real-time updates

6. Optional Enhancements

Sort books by category, author, or title

Notifications for book availability

Integration with email or other APIs

7. Skills Highlighted

Java programming

Spring Boot and backend development

Frontend web development

Database management and SQL queries

Problem-solving and debugging


## Demo


https://github.com/user-attachments/assets/cc6a3134-b622-4a02-908c-8bea8c350854

## Installation

Step 1: Clone the Repository

Open Command Prompt or PowerShell.

Navigate to the folder where you want to store the project:

cd C:\Users\DELL\Desktop


Clone your repository from GitHub:

git clone https://github.com/DeveloperAravinth0027/Book-Management-System.git


Go inside the project folder:

cd "Book-Management-System"

Step 2: Backend Setup (Spring Boot + Java)

Make sure you have Java JDK installed (preferably JDK 11 or above) and Maven. Check:

java -version
mvn -version


Navigate to the backend folder if your backend is in a separate folder (e.g., BookManagementSystemBackend):

cd backend   # replace 'backend' with your folder name


Install dependencies and build the project:

mvn clean install


Run the Spring Boot application:

mvn spring-boot:run


✅ The backend server should start, usually on http://localhost:8080
.

Step 3: Frontend Setup (HTML, CSS, JavaScript)

Open a new terminal and go to your frontend folder (e.g., frontend):

cd frontend   # replace 'frontend' with your folder name


If it’s pure HTML/CSS/JS, you can simply open index.html in your browser.
If you’re using Vite, React, or Node.js, do the following:

npm install
npm start


✅ The frontend server should start, usually on http://localhost:3000
 (React/Vite) or just open index.html for plain HTML/JS.

Step 4: Connect Frontend with Backend

Make sure your frontend API calls point to the backend URL, usually:

http://localhost:8080/api/books


If you have AJAX/fetch requests, update the URLs to match your backend server.

Step 5: Testing the System

Open your frontend in a browser.

Try Add, Edit, Delete, View book operations.

Check if changes reflect in the backend database.

Step 6: Optional (Database Setup)

Make sure your SQL database is running (MySQL, PostgreSQL, etc.).

Import the database schema if provided:

CREATE DATABASE book_management;
USE book_management;

-- run the provided SQL script if available


Update application.properties in Spring Boot with your DB credentials:

spring.datasource.url=jdbc:mysql://localhost:3306/book_management
spring.datasource.username=root
spring.datasource.password=yourpassword

    