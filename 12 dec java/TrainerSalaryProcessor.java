import java.util.Scanner;

public class TrainerSalaryProcessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalPayout = 0;
        for (int i = 1; i <= 3; i++) {
            System.out.println("\nTrainer " + i );
            System.out.print("Enter trainer name: ");
            String name = sc.nextLine().trim();
            System.out.print("Enter base salary: ");
            double baseSalary = sc.nextDouble();
            System.out.print("Enter working days (1-31): ");
            int workingDays = sc.nextInt();
            System.out.print("Enter days present: ");
            int presentDays = sc.nextInt();
            System.out.print("Enter approved paid leave days: ");
            int paidLeave = sc.nextInt();
            sc.nextLine(); // clear buffer
            if (baseSalary <= 0) {
                System.out.println("Invalid salary! Base salary must be greater than 0.");
                continue;
            }
            if (workingDays < 1 || workingDays > 31) {
                System.out.println("Invalid working days! Must be between 1 and 31.");
                continue;
            }
            if (presentDays < 0 || paidLeave < 0) {
                System.out.println("Invalid days! Present days and paid leave cannot be negative.");
                continue;
            }
            if (presentDays + paidLeave > workingDays) {
                System.out.println("Invalid leave/attendance! Sum of present days and paid leave cannot exceed working days.");
                continue;
            }
            int payableDays = presentDays + paidLeave;
            double dailyRate = baseSalary / workingDays;
            double attendancePercent = (payableDays * 100.0) / workingDays;
            double grossPayable = dailyRate * payableDays;
            double penalty = 0;
            if (attendancePercent < 75.0) {
                penalty = baseSalary * 0.02;
            }
            double finalPayable = grossPayable - penalty;
            if (finalPayable < 0) {
                finalPayable = 0;
            }
            totalPayout += finalPayable;
            System.out.println("\nTrainer Name: " + name);
            System.out.println("Daily Rate: " + dailyRate);
            System.out.println("Payable Days: " + payableDays);
            System.out.println("Attendance Percentage: " + attendancePercent + "%");
            System.out.println("Gross Payable: " + grossPayable);
            System.out.println("Penalty: " + penalty);
            System.out.println("Final Payable: " + finalPayable);
        }
        System.out.println("\nTotal Payout for Trainers: " + totalPayout);
        sc.close();
    }
}
