# Employee Management System (Java)

A **console-based Employee Management System** built in Java, designed with **modular architecture** where each CRUD operation is separated into its own class. This makes it **easy to maintain, extend, and debug**.

---

## Features

- Add new employees  
- View employee details by ID  
- Update existing employee information  
- Delete employees  
- List all employees  

---

## Project Structure

```
EmployeeManagementSystem/
│
├── Employee.java             // Employee data class
├── EmployeeOperations.java   // Manages list of employees
├── AddEmployee.java          // Add operation
├── ViewEmployee.java         // View operation
├── UpdateEmployee.java       // Update operation
├── RemoveEmployee.java       // Delete operation
├── ListEmployees.java        // List all employees
└── Main.java                 // Main menu & program entry point
```

---

## Technologies Used

- Java SE 22  
- Console-based interface (Scanner for input)  
- ArrayList for storing employee data in memory  

---

## How to Run

1. Clone or download the repository.
2. Open the project in your favorite IDE (e.g., VSCode, IntelliJ IDEA, Eclipse).  
3. Compile all `.java` files:  

   ```bash
   javac *.java
   ```

4. Run the Main class:

   ```bash
   java Main
   ```

5. Follow the **menu prompts** to perform operations like adding, viewing, updating, deleting, or listing employees.  

---

## Usage Example

```
--- Employee Management System ---
1. Add Employee
2. View Employee
3. Update Employee
4. Delete Employee
5. List All Employees
6. Exit
Choose an option: 1
Enter Employee Name: John Doe
Enter Employee Department: IT
Enter Employee Role: Developer
Enter Employee Salary: 50000
Employee Added successfully!!
```

---

## Notes

- **Single Scanner**: Only one Scanner object is used throughout the program to avoid input buffering issues.  
- **Auto-generated Employee ID**: IDs are automatically generated sequentially.  
- **Data Persistence**: Currently, data is stored in memory and will reset when the program exits. Future improvements may include file or database storage.

---

## Future Enhancements

- Save employee data to a file (CSV, JSON) or database  
- GUI version using JavaFX or Swing  
- Role-based authentication  
- Advanced search and filtering  
