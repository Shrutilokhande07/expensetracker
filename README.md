Expense Tracker
A small full-stack CRUD application to record and manage daily expenses, built with Spring Boot,
MySQL and plain HTML, CSS and JavaScript.
Features
Add, view, edit and delete expenses
Confirmation before deleting
Search by title and filter by category
Total of the expenses currently shown
Validation in both the form and the backend
Responsive styling with a custom SVG background
Tech Stack  Layer  Technology  Backend
Java, Spring Boot (Spring Web, Spring Data JPA, Validation)
Database
MySQL
Frontend
HTML, CSS, JavaScript (Fetch API)
Build tool
Maven
IDE
Eclipse
Project Structure
src/main/java/com/example/expensetracker/
ExpensetrackerApplication.java
Expense.java
ExpenseRepository.java
ExpenseController.java
src/main/resources/
application.properties
static/
index.html
app.js
style.css
bg.svg
pom.xml
Getting Started
Prerequisites
JDK 17 or later
MySQL Server
Eclipse IDE (or any Java IDE)
Setup
1. Clone the repository:
bash
git clone https://github.com/Shrutilokhande07/expensetracker.git
2. Create the database:
sql
CREATE DATABASE expense_db;
3. Set your MySQL username and password in 
src/main/resources/application.properties :
properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8081
4. In Eclipse, choose File > Import > Maven > Existing Maven Projects.
5. Run 
ExpensetrackerApplication.java as a Java Application.
6. Open 
http://localhost:8081
API Endpoints
Method
URL
Description
Success status
GET
/api/expenses
List all expenses
200
POST
/api/expenses
Add an expense
201
PUT
/api/expenses/{id}
Update an expense
200
DELETE
/api/expenses/{id}
Delete an expense
204
Sample request body
json
{
}
"title": "Lunch",
"amount": 180,
"category": "Food",
"expenseDate": "2026-12-03",
"notes": "With friends"
Future Improvements
Service layer
Monthly summary
User login
