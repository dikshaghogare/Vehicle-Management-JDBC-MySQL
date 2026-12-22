# 🚗 Vehicle Management System Using JDBC and MySQL

## 📌 1. Project Overview

The **Vehicle Management System** is a Java-based console application developed using JDBC and MySQL.

This application manages vehicle records for two types of vehicles: **Car and Bike**. It allows users to perform database operations such as Insert, View, Update, and Delete.

The project uses a single MySQL table to store both Car and Bike details.

## ✨ 2. Project Features

- Insert Car details.
- Insert Bike details.
- View all vehicle records.
- Search vehicle details by ID.
- Update existing vehicle details.
- Delete vehicle records.
- Store Car and Bike records in a single database table.
- Use a separate DAO interface and database operation implementation.
- Handle cases where a vehicle ID does not exist during search and update operations.
- Properly close database resources such as Connection, Statement, PreparedStatement, and ResultSet.

## 🛠️ 3. Technologies Used

- **Programming Language:** Java
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **IDE:** Eclipse
- **Library:** Lombok

## 🏗️ 4. Project Architecture

The project follows a layered architecture to separate application logic and database operations.

### POJO Package

Contains the vehicle-related classes.

- `Vehicle.java` – Base class containing common vehicle properties.
- `Car.java` – Subclass of Vehicle containing car-specific properties.
- `Bike.java` – Subclass of Vehicle containing bike-specific properties.

### DAO Package

- `VehicleDao.java` – Defines the methods required for vehicle database operations.

### Operation Package

- `VehicleDatabaseOperation.java` – Implements the DAO interface and performs database operations using JDBC.

### Service Package

- `VehicleService.java` – Handles user input, menu operations, and application business logic.

### Main Package

- `MainClass.java` – Entry point of the application. It creates the service class object and starts the Vehicle Management System.

## 📂 5. Project Folder Structure

```text
Vehicle-Management-System
│
├── src
│   └── com
│       └── jdbc
│           └── vehicle
│               │
│               ├── pojo
│               │   ├── Vehicle.java
│               │   ├── Car.java
│               │   └── Bike.java
│               │
│               ├── dao
│               │   └── VehicleDao.java
│               │
│               ├── operation
│               │   └── VehicleDatabaseOperation.java
│               │
│               ├── service
│               │   └── VehicleService.java
│               │
│               └── main
│                   └── MainClass.java
│
└── db_info.properties
```

## 🗄️ 6. Database Setup

The project uses MySQL to store vehicle information.

### Step 1: Create Database

```sql
CREATE DATABASE vehicle_management;
```

### Step 2: Select Database

```sql
USE vehicle_management;
```

### Step 3: Create Vehicles Table

```sql
CREATE TABLE vehicles (
    vehicle_id INT PRIMARY KEY AUTO_INCREMENT,
    vehicle_type VARCHAR(20) NOT NULL,
    brand VARCHAR(50),
    model VARCHAR(50),
    price DOUBLE,
    color VARCHAR(30),
    number_of_doors INT,
    transmission_type VARCHAR(30),
    engine_capacity INT,
    bike_type VARCHAR(30),
    fuel_type VARCHAR(30)
);
```

## ⚙️ 7. Database Configuration

The project uses a `db_info.properties` file to maintain database connection details separately from the Java code.

The file contains properties such as the JDBC driver, database URL, database name, username, and password.

Java's `Properties` class is used to read these configuration values, which are then used to establish the JDBC connection.

## 👩‍💻 8. Author

**Diksha Ghogare**

## 📌 9. Project Type

**Core Java Project**
