public class ListEmployees {
    private final EmployeeOperations operations;

    public ListEmployees(EmployeeOperations operations) {
        this.operations = operations;
    }
    
    public void execute() {
        System.out.println("List of Employees : ");
        System.out.println("ID |  Name  | Dept | Role | Salary");
        for(Employee emp : operations.getEmployees()) {
            emp.printEmployee();
            System.out.println("---------------------------");
        }
    }
}
