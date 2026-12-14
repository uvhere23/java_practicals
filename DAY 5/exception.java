public class exception{
    public static void main(String[] args) {
    int a=10;
    int b=0;
    try {
        int div = a/b;
        System.out.println("answer" + div);
    }
    catch(ArithmeticException e) {
    System.out.println("cannot divide by zero");
}
    System.out.println("program continues ");
}
}