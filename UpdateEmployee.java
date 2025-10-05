import java.util.Scanner;

public class UpdateEmployee {
    private final EmployeeOperations operations;
    private final Scanner sc;
    public UpdateEmployee(EmployeeOperations operations, Scanner sc) {
        this.operations = operations;
        this.sc = sc;
    }

    public void execute() {
        System.out.print("Enter Employee id to update : ");
        int id = sc.nextInt();
        sc.nextLine();
        for(Employee emp : operations.getEmployees()) {
            if(emp.getId() == id) {
                System.out.print("Enter Employee Name : ");
                String name = sc.nextLine();
                System.out.print("Enter Employee Department : ");
                String dept = sc.nextLine();
                System.out.print("Enter Employee Role : ");
                String role = sc.nextLine();
                System.out.print("Enter Employee Salary : ");
                int salary = sc.nextInt();
                emp.updateEmployee(id, name, dept, role, salary);
                System.out.println("Employee updated successfully!");
                return;
            }
        }
        System.out.println("No Employee found with given ID!");
    }
}
