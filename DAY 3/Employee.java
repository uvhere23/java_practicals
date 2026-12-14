public class Employee {
    int employeeId;
    String name;
    double salary;

    public Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee emp1 = new Employee(201, "Vikram", 55000.0);
        Employee emp2 = new Employee(202, "Kavita", 62000.0);

        emp1.displayDetails();
        System.out.println("---");
        emp2.displayDetails();
    }
}
