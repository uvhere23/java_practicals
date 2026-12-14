public class GradeCalculator {
    public static void main(String[] args) {
        int marks = 84;
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks: " + marks + ". Enter a value from 0 to 100.");
        } else if (marks >= 90) {
            // Covers 90 through 100
            System.out.println("Marks: " + marks + " -> Grade: A (Outstanding)");
        } else if (marks >= 80) {
            // Covers 80 through 89 (since marks is less than 90)
            System.out.println("Marks: " + marks + " -> Grade: B (Strong)");
        } else if (marks >= 70) {
            // Covers 70 through 79 (since marks is less than 80)
            System.out.println("Marks: " + marks + " -> Grade: C (Satisfactory)");
        } else if (marks >= 60) {
            // Covers 60 through 69 (since marks is less than 70)
            System.out.println("Marks: " + marks + " -> Grade: D (Passing)");
        } else {
            // Covers 0 through 59
            System.out.println("Marks: " + marks + " -> Grade: F (Failing)");
        }
}
}