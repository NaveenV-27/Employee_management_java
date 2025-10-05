public class Employee {
    private int empId;
    private String name;
    private String department;
    private String role;
    private int salary;

    public void printEmployee() {
        System.out.printf("%d | %s | %s | %s | %d \n", this.empId, this.name, this.department, this.role, this.salary);
    }

    public Employee(int id, String name, String dept, String role, int salary) {
        this.empId = id;
        this.name = name;
        this.department = dept;
        this.role = role;
        this.salary = salary;
    }
    public void updateEmployee(int id, String name, String dept, String role, int salary) {
        this.empId = id;
        this.name = name;
        this.department = dept;
        this.role = role;
        this.salary = salary;
    }
    
    public int getId() {
        return this.empId;
    }
    // public static void main(String[] args) {

    //     System.out.println("List of Employees : ");
    //     System.out.println("ID |  Name  | Dept | Role | Salary");
    //     Employee emp = new Employee(10, "Naveen", "CSE ", "Engg", 20000);
    //     emp.printEmployee();
    // }
}