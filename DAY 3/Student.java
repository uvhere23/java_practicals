public class Student {
    String name;
    int rollNumber;
    String branch;

    public Student(String name, int rollNumber, String branch) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
    }

    public static void main(String[] args) {
        Student student1 = new Student("Rohan", 101, "Computer Science");
        Student student2 = new Student("Ananya", 102, "Electronics");

        student1.displayDetails();
        System.out.println("---");
        student2.displayDetails();
    }
}