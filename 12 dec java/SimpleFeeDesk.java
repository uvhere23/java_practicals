import java.util.Scanner;

// Custom exception for invalid payment rules
class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

public class SimpleFeeDesk {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();

        System.out.print("Enter Student Name: ");
        String studentName = scanner.nextLine().trim();

        double courseFee = readPositiveNumber(scanner, "Enter Course Fee: ");

        double[] installments = new double[50]; // stores up to 50 installments
        int installmentCount = 0;
        double totalPaid = 0;

        while (totalPaid < courseFee) {
            double remaining = courseFee - totalPaid;
            System.out.printf("Remaining Fee: %.2f%n", remaining);

            double amountPaid = readNumber(scanner, "Enter Amount Paid: ");

            try {
                validatePayment(amountPaid, remaining);

                installments[installmentCount] = amountPaid;
                installmentCount++;
                totalPaid += amountPaid;

                String status = calculateStatus(courseFee, totalPaid);
                displayReceipt(studentId, studentName, courseFee, totalPaid, installments, installmentCount, status);

                if (totalPaid >= courseFee) {
                    break;
                }

                System.out.print("Add another installment? (y/n): ");
                String answer = scanner.nextLine().trim().toLowerCase();
                if (!answer.equals("y")) {
                    break;
                }

            } catch (InvalidPaymentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    // Reads a number safely and rejects non-numeric text
    public static double readNumber(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            try {
                return Double.parseDouble(text);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    // Ensures course fee is greater than 0
    public static double readPositiveNumber(Scanner scanner, String prompt) {
        while (true) {
            double value = readNumber(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Amount must be greater than 0.");
        }
    }

    // Checks business rules for a payment
    public static void validatePayment(double amountPaid, double remainingFee) throws InvalidPaymentException {
        if (amountPaid < 0) {
            throw new InvalidPaymentException("Payment cannot be negative.");
        }
        if (amountPaid == 0) {
            throw new InvalidPaymentException("Payment cannot be zero.");
        }
        if (amountPaid > remainingFee) {
            throw new InvalidPaymentException("Payment cannot exceed remaining fee (" + String.format("%.2f", remainingFee) + ").");
        }
    }

    // Calculates payment status
    public static String calculateStatus(double courseFee, double totalPaid) {
        if (totalPaid >= courseFee) {
            return "Paid";
        } else if (totalPaid > 0) {
            return "Partially Paid";
        } else {
            return "Pending";
        }
    }

    // Prints the receipt
    public static void displayReceipt(
            String studentId,
            String studentName,
            double courseFee,
            double totalPaid,
            double[] installments,
            int installmentCount,
            String status
    ) {
        double balance = courseFee - totalPaid;

        System.out.println("\n--- FEE RECEIPT ---");
        System.out.println("Student ID   : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.printf("Course Fee   : %.2f%n", courseFee);
        System.out.println("Installments:");
        for (int i = 0; i < installmentCount; i++) {
            System.out.printf("  Installment %d: %.2f%n", i + 1, installments[i]);
        }
        System.out.printf("Total Paid   : %.2f%n", totalPaid);
        System.out.printf("Balance Due  : %.2f%n", balance);
        System.out.println("Status       : " + status);
        System.out.println("-------------------\n");
    }
}
