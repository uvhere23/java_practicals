import java.util.Scanner;

public class StudentResultAnalysis {

    static String[] subjects = {
        "Java",
        "Database",
        "Web Technology",
        "Computer Networks",
        "Software Testing"
    };

    static int getTotal(int[] marks) {
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }
        return sum;
    }

    static double getAverage(int[] marks) {
        return getTotal(marks) / (double) marks.length;
    }

    static boolean isPassed(int[] marks) {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 35) {
                return false;
            }
        }
        return true;
    }

    static char getGrade(int[] marks, boolean passed) {
        if (!passed) {
            return 'F';
        }
        double avg = getAverage(marks);
        if (avg >= 85) {
            return 'A';
        } else if (avg >= 70) {
            return 'B';
        } else if (avg >= 55) {
            return 'C';
        } else {
            return 'D';
        }
    }

    static void printHighestAndLowest(int[] marks) {
        int maxIdx = 0;
        int minIdx = 0;

        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > marks[maxIdx]) {
                maxIdx = i;
            }
            if (marks[i] < marks[minIdx]) {
                minIdx = i;
            }
        }

        System.out.println("Highest Mark (Strongest): " + marks[maxIdx] + " in " + subjects[maxIdx]);
        System.out.println("Lowest Mark (Weakest): " + marks[minIdx] + " in " + subjects[minIdx]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalStudents = 10;
        double classAvgSum = 0;

        for (int s = 1; s <= totalStudents; s++) {
            System.out.println("\n--- Student " + s + " ---");
            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();

            int[] marks = new int[subjects.length];
            boolean validInput = true;

            for (int i = 0; i < subjects.length; i++) {
                System.out.print("Enter marks for " + subjects[i] + " (0-100): ");
                int m = sc.nextInt();
                if (m < 0 || m > 100) {
                    System.out.println("Invalid marks! Must be between 0 and 100.");
                    validInput = false;
                    break;
                }
                marks[i] = m;
            }
            sc.nextLine(); // clear buffer

            if (!validInput) {
                s--; // repeat current student entry
                continue;
            }

            int total = getTotal(marks);
            double avg = getAverage(marks);
            boolean passed = isPassed(marks);
            char grade = getGrade(marks, passed);
            classAvgSum += avg;

            System.out.println("\nStudent Name: " + name);
            System.out.println("Total Marks: " + total + " / 500");
            System.out.println("Average: " + avg);
            System.out.println("Status: " + (passed ? "PASS" : "FAIL"));
            System.out.println("Grade: " + grade);
            printHighestAndLowest(marks);
        }

        double classAverage = classAvgSum / totalStudents;
        System.out.println("\nClass Average across " + totalStudents + " students: " + classAverage);
        sc.close();
    }
}
