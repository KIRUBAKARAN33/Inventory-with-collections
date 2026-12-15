# Inventory Management System

## Project Description
This is a Java-based Inventory Management System developed using the Java Collections API. It stores product details using a HashMap and provides sorting and low-stock reporting features.

## Features
- Stores items using HashMap with item code as the key.
- Displays all inventory items.
- Sorts products by name in alphabetical order.
- Sorts products by price in ascending order.
- Sorts products by quantity in ascending order.
- Generates a low-stock report for items with quantity below 5.

## Technologies Used
- Java
- HashMap
- ArrayList
- Collections API
- Comparator

## Project Structure
```text
InventoryManagement/
│
├── InventoryManagement.java
└── README.md
```

## How to Run

1. Clone or download this repository.
2. Open the project in VS Code.
3. Open the terminal.
4. Compile the Java program:

```bash
javac InventoryManagement.java
```

5. Run the program:

```bash
java InventoryManagement
```

## Sample Output
The program displays:
- All inventory items.
- Items sorted by name.
- Items sorted by price.
- Items sorted by quantity.
- Low-stock report.

## Low Stock Condition
Products with a quantity of less than 5 are displayed in the low-stock report.

## Learning Outcomes
- Understanding HashMap and ArrayList.
- Using Java Collections API.
- Sorting objects using Comparator.
- Filtering inventory items based on conditions.

## Author
Java Programming Intern

## Project Status
Completed
