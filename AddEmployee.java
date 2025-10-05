import java.util.ArrayList;
import java.util.Scanner;

public class AddEmployee {
    private final EmployeeOperations operations;
    private final Scanner sc;

    public AddEmployee(EmployeeOperations operations, Scanner sc) {
        this.operations = operations;
        this.sc = sc;
    }

    public void execute() {
        System.out.print("Enter Employee Name : ");
        String name = sc.nextLine();
        System.out.print("Enter Employee Department : ");
        String dept = sc.nextLine();
        System.out.print("Enter Employee Role : ");
        String role = sc.nextLine();
        System.out.print("Enter Employee Salary : ");
        int salary = sc.nextInt();
        sc.nextLine();
        ArrayList<Employee> list = operations.getEmployees();
        int id = list.size() > 0 ? list.get(list.size()-1).getId() + 1 : 1;
        Employee emp = new Employee(id, name, dept, role, salary);
        list.add(emp);
        System.out.println("Employee Added successfully!!");
    }
}
