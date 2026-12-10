# Warehouse Management System

## Project Overview

The Warehouse Management System is a console-based Java application developed to manage basic warehouse operations. It helps users maintain product information, track inventory, manage warehouse locations, handle supplier details, and process purchase orders.

The project is developed using Core Java and Object-Oriented Programming concepts. It provides a simple menu-driven interface that allows users to perform different warehouse management operations.

## Features

### 1. Product Management
- Add new products.
- View all products.
- Search products using Product ID.
- Update product details.
- Delete products.

### 2. Inventory Management
- Add stock to existing products.
- Remove stock from products.
- Check available stock.
- View inventory details.
- Display low-stock alerts.

### 3. Warehouse Location Management
- Add warehouse locations.
- View all warehouse locations.
- Search locations using Location ID.
- Update location details.
- Assign products to warehouse locations.
- Delete warehouse locations when they are not assigned to products.

### 4. Supplier Management
- Add new suppliers.
- View supplier details.
- Search suppliers using Supplier ID.
- Update supplier information.
- Delete suppliers when they are not linked to purchase orders.

### 5. Purchase Management
- Create purchase orders.
- View purchase orders.
- Receive pending purchase orders.
- Automatically update product stock after receiving an order.

## Technologies Used

- **Programming Language:** Java
- **IDE:** Eclipse IDE / Visual Studio Code
- **Concepts:** Object-Oriented Programming (OOP)
- **Data Structures:** ArrayList
- **Input Handling:** Scanner
- **Application Type:** Console-Based Application

## Project Structure

```text
WarehouseManagementSystem/
│
└── src/
    └── warehouse/
        ├── Main.java
        ├── Product.java
        ├── WarehouseLocation.java
        ├── Supplier.java
        └── PurchaseOrder.java
```

## Class Description

| Class | Description |
|---|---|
| Main.java | Contains the main menu and application logic. |
| Product.java | Stores and manages product information. |
| WarehouseLocation.java | Stores warehouse and storage location details. |
| Supplier.java | Stores supplier information. |
| PurchaseOrder.java | Handles purchase order information and status. |

## How to Run the Project

### Step 1: Open the Project
Open the project in Eclipse IDE or Visual Studio Code.

### Step 2: Compile the Project

If using the terminal from the project root directory:

```bash
javac -d out src/warehouse/*.java
```

### Step 3: Run the Application

```bash
java -cp out warehouse.Main
```

## Application Workflow

1. Start the application.
2. Select a module from the main menu.
3. Perform the required operation.
4. Enter the requested information.
5. View the updated information.
6. Return to the main menu or exit the application.

## Important Notes

- The application uses ArrayList to store data.
- Data is maintained in memory while the application is running.
- Data is not permanently stored in a database or file.
- All operations are performed through the console.
- Receiving a purchase order automatically increases the available stock of the associated product.
- A low-stock alert is displayed when product quantity is 5 or below.

## Learning Outcomes

Through this project, the following concepts are implemented and practised:

- Classes and Objects
- Constructors
- Encapsulation
- Getters and Setters
- ArrayList
- Methods
- Loops and Conditional Statements
- Object-Oriented Programming
- Basic Inventory and Purchase Management Logic

## Conclusion

The Warehouse Management System provides a simple way to understand and implement basic warehouse operations using Java. It demonstrates how different classes interact with each other to manage products, inventory, warehouse locations, suppliers, and purchase orders. This project also provides practical experience in applying Object-Oriented Programming concepts to a real-world management scenario.
