# 🩸 BloodSync — Blood Bank Management System

BloodSync is a web-based **Blood Bank Management System** developed to simplify blood donor registration, blood requests, blood stock management, and administrative operations.

The system provides a centralized platform where donors can register, hospitals/users can request blood, and administrators can manage donors, blood requests, and available blood stock.

## 🚀 Features

### 👤 Donor Management

* Donor registration
* Donor information management
* Blood group-based donor management

### 🏥 Blood Request Management

* Submit blood requests
* Manage incoming blood requests
* Track request information and status

### 🩸 Blood Stock Management

* Manage available blood stock
* Update blood group quantities
* View current blood availability

### 🔐 Admin Panel

* Admin login
* Admin dashboard
* Manage donors
* Manage blood requests
* Manage blood stock

### 📧 Email Support

* Email-related functionality for system notifications and communication.

## 🛠️ Technologies Used

### Frontend

* HTML5
* CSS3
* JavaScript

### Backend

* Java
* Java Servlets
* JSP
* JDBC

### Database

* MySQL

### Server

* Apache Tomcat

### Development Environment

* Eclipse IDE
* Git & GitHub

## 📂 Project Structure

```text
BloodSync/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── in/
│       │       └── bloodsync/
│       │           ├── dao/
│       │           ├── dbutil/
│       │           ├── pojo/
│       │           └── servlet/
│       │               └── api/
│       │
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── lib/
│           │   └── web.xml
│           ├── css/
│           ├── html/
│           ├── images/
│           ├── javascript/
│           └── index.html
│
└── .gitignore
```

## ⚙️ Requirements

Before running BloodSync locally, install:

* JDK 17 or compatible Java version
* Eclipse IDE
* Apache Tomcat 10+
* MySQL Server
* MySQL Workbench (optional)
* Git

## 🗄️ Database Setup

1. Install and start MySQL.
2. Create a database named:

```sql
CREATE DATABASE bloodsync;
```

3. Create the required tables using the SQL queries provided with the project.
4. Configure the database connection according to your local MySQL credentials.

> **Security Note:** Never upload real database passwords, email passwords, API keys, or other secrets to a public GitHub repository. Use environment variables or a local configuration file for production deployments.

## ▶️ How to Run

1. Clone the repository:

```bash
git clone https://github.com/ashwini7654/Bloodsync.git
```

2. Import the project into Eclipse.

3. Configure Apache Tomcat.

4. Configure the MySQL database.

5. Update the local database configuration.

6. Add the project to the Tomcat server.

7. Start the Tomcat server.

8. Open the application in your browser.

Example:

```text
http://localhost:8080/BloodSync/
```

## 🔄 Git Workflow

After making changes to the project locally:

```bash
git add .
git commit -m "Updated BloodSync"
git push
```

The changes will then be uploaded to the GitHub repository.

## 🎯 Future Enhancements

* Online blood availability search
* Email/SMS notifications
* Hospital account management
* Advanced admin analytics
* Blood donation history
* Role-based authentication
* Cloud deployment
* Responsive mobile-first interface

## 👨‍💻 Developer

**Ashwini Kumar**

Java Full Stack Developer

### Technologies

`Java` `Servlet` `JSP` `JDBC` `MySQL` `HTML` `CSS` `JavaScript` `Git` `GitHub`

---

⭐ If you find this project useful, consider giving it a star on GitHub.
