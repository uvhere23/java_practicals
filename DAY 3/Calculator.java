public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return Double.NaN;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        double x = 24.0;
        double y = 6.0;

        System.out.println("Addition: " + calc.add(x, y));
        System.out.println("Subtraction: " + calc.subtract(x, y));
        System.out.println("Multiplication: " + calc.multiply(x, y));

        double quotient = calc.divide(x, y);
        if (!Double.isNaN(quotient)) {
            System.out.println("Division: " + quotient);
        }

        // Test division by zero
        System.out.println("--- Testing Division by Zero ---");
        double zeroResult = calc.divide(x, 0);
        if (!Double.isNaN(zeroResult)) {
            System.out.println("Division: " + zeroResult);
        }
    }
}