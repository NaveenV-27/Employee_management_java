import java.util.Scanner;

public class ViewEmployee {
    private final EmployeeOperations operations;
    private final Scanner sc;
    public ViewEmployee(EmployeeOperations operations, Scanner sc) {
        this.operations = operations;
        this.sc = sc;
    }
    public void execute() {
        System.out.print("Enter Employee id to Find Employee : ");
        int id = sc.nextInt();
        sc.nextLine();
        
        for(Employee emp : operations.getEmployees()) {
            if(emp.getId() == id) {
                emp.printEmployee();
                return;
            }
        }
        System.out.println("Employee not found!");
    }
}
