import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeOperations operations = new EmployeeOperations();
        Scanner sc = new Scanner(System.in);
        AddEmployee add = new AddEmployee(operations, sc);
        RemoveEmployee delete = new RemoveEmployee(operations, sc);
        ViewEmployee view = new ViewEmployee(operations, sc);
        UpdateEmployee update = new UpdateEmployee(operations, sc);
        ListEmployees list = new ListEmployees(operations);

        while(true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. List All Employees");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> add.execute();
                case 2 -> view.execute();
                case 3 -> update.execute();
                case 4 -> delete.execute();
                case 5 -> list.execute();
                case 6 -> {
                    System.out.println("Exiting the program!!!");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again");
            }
        }
    }
}
