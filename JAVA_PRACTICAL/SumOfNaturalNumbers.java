public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        int n = 10; // Assign any positive integer n
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum of first " + n + " natural numbers is: " + sum);
    }
}
