# Nalam - Pharmacy Management System

**Nalam** (meaning "Wellness" or "Well-being" in Tamil) is a robust, console-based Pharmacy Management System built with Java and MySQL. It follows the **MVC (Model-View-Controller)** architectural pattern to provide a clean, maintainable, and scalable codebase for managing pharmacy operations, inventory, and customer orders.

## 🚀 Features

### 👤 User Roles
- **Pharmacist:** 
  - Manage Medicine Inventory (Add, Update Stock, Delete).
  - View all registered Customers.
  - Track all customer Orders.
- **Customer:** 
  - Browse available medicines with real-time stock updates.
  - Search for medicines by keyword.
  - Place orders with quantity validation.
  - View personal purchase history.

### 🛠️ Core Functionality
- **Inventory Management:** Full CRUD operations for medicines including stock control.
- **Transaction Handling:** Secure ordering system with atomic database transactions (Commit/Rollback).
- **Authentication:** Secure registration and login system with role-based access control.
- **Search System:** Efficient medicine lookup using keyword-based SQL queries.
- **Data Persistence:** Persistent storage using MySQL with a normalized schema.

## 🏗️ Architecture

The project is structured following the MVC pattern and organized into the following layers:

- **`controller`**: Orchestrates the flow between the View and Service layers.
- **`model`**: Defines core entities (`User`, `Medicine`, `Order`).
- **`view`**: Handles console UI components and user interaction logic.
- **`service`**: Implements business logic and validation rules.
- **`repository`**: Handles direct database interactions (DAO layer).
- **`dto`**: Data Transfer Objects for complex data views (e.g., `OrderDetails`).
- **`db`**: Database connection management.
- **`exception`**: Custom exceptions for domain-specific error handling.

## 🛠️ Technology Stack

- **Language:** Java (JDK 8+)
- **Database:** MySQL
- **Driver:** MySQL Connector/J 9.6.0
- **Design Pattern:** Model-View-Controller (MVC)

## ⚙️ Setup & Installation

### Prerequisites
- Java Development Kit (JDK) 8 or higher.
- MySQL Server.
- MySQL Connector/J (included in `.idea/libraries`).

### Database Configuration
1. Create a MySQL database named `nalamDB`.
2. Run the following SQL script to set up the schema:

```sql
CREATE DATABASE nalamDB;
USE nalamDB;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('PHARMACIST', 'CUSTOMER') NOT NULL
);

CREATE TABLE medicines (
    medicineId BIGINT AUTO_INCREMENT PRIMARY KEY,
    medicineName VARCHAR(255) NOT NULL,
    pharmacistId INT,
    description TEXT,
    price DOUBLE NOT NULL,
    expiryDate BIGINT, 
    stock BIGINT NOT NULL,
    FOREIGN KEY (pharmacistId) REFERENCES users(id)
);

CREATE TABLE orders (
    orderId BIGINT AUTO_INCREMENT PRIMARY KEY,
    customerId INT,
    medicineId BIGINT,
    quantity INT NOT NULL,
    orderDate BIGINT,
    orderPrice DOUBLE NOT NULL,
    FOREIGN KEY (customerId) REFERENCES users(id),
    FOREIGN KEY (medicineId) REFERENCES medicines(medicineId)
);
```

3. Configure your credentials in `src/db/DBConnection.java`:
   ```java
   private static String USERNAME = "your_username";
   private static String PASSWORD = "your_password";
   private static String URL = "jdbc:mysql://localhost:3306/nalamDB";
   ```

### Running the Application
1. Clone the repository.
2. Add the `mysql-connector-j-9.6.0.jar` to your project's classpath.
3. Compile and run the entry point: `src/Nalam.java`.

## 📂 Project Structure
```text
Nalam/
├── src/
│   ├── controller/      # Business flow coordination
│   ├── db/              # DB connection & configuration
│   ├── dto/             # Data Transfer Objects
│   ├── exception/       # Custom Exception classes
│   ├── model/           # Entity models (User, Medicine, Order)
│   ├── repository/      # SQL-based Data Access (DAO)
│   ├── service/         # Business Logic & Validation
│   ├── utils/           # Utility helpers (ConsoleInput)
│   ├── view/            # Console UI logic
│   └── Nalam.java       # App Entry Point
└── README.md
```

## 🤝 Contributing
Contributions are welcome! If you'd like to improve Nalam, feel free to fork the repository and submit a pull request.
