public class SwitchCalculator {
    public static void main(String[] args) {
        // Assign values directly
        int choice = 3;      // 1: Add, 2: Subtract, 3: Multiply, 4: Divide
        double num1 = 20;
        double num2 = 5;

        System.out.println("=== Calculator Menu ===");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("Selected Option: " + choice);

        switch (choice) {
            case 1:
                System.out.println("Result (Addition): " + (num1 + num2));
                break;
            case 2:
                System.out.println("Result (Subtraction): " + (num1 - num2));
                break;
            case 3:
                System.out.println("Result (Multiplication): " + (num1 * num2));
                break;
            case 4:
                if (num2 == 0) {
                    System.out.println("Error: Cannot divide by zero.");
                } else {
                    System.out.println("Result (Division): " + (num1 / num2));
                }
                break;
            default:
                System.out.println("Invalid choice. Assign a value between 1 and 4.");
                break;
        }
    }
}

