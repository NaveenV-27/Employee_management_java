import java.util.Scanner;

public class RemoveEmployee {
    private final EmployeeOperations operations;
    private final Scanner sc;

    public RemoveEmployee(EmployeeOperations operations, Scanner sc) {
        this.operations = operations;
        this.sc = sc;
    }
    
    public void execute() {
        System.out.print("Enter Employee id to delete : ");
        int id = sc.nextInt();
        sc.nextLine();
        
        for(Employee emp : operations.getEmployees()) {
            if(emp.getId() == id) {
                operations.getEmployees().remove(emp);
                System.out.println("Employee Deleted Succesfully!");
                return;
            }
        }
        System.out.println("No Employee found with given Id");
    }
}
