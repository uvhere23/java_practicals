public class finallyhandling {
   public static void main(String[] args) {
    try {
        System.out.println("opening operation");
        int answer = 10/2;
        System.out.println(answer);
    } catch (ArithmeticException e) 
    {
        System.out.println("calculation failed");
    } finally 
    {
        System.out.println("Cleanup step");
    }
   }
}