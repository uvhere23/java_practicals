import java.util.Scanner;

public class UserInputDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter full name: ");
        String name = sc.nextLine();

        System.out.println("enter age: ");
        int age = sc.nextInt();

        System.out.println("enter percentage: ");
        double percentage = sc.nextDouble();

        System.out.println("name: " + name);
        System.out.println("Age: " + age );
        System.out.println("percentage: " + percentage);

        sc.close();
    }
}
