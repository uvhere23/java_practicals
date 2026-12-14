import java.util.Scanner;

public class workshop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter participant name (or type Exit to stop): ");
            String name = sc.nextLine().trim();

            if (name.equalsIgnoreCase("Exit")) {
                System.out.println("Program closed.");
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Invalid name! Name cannot be blank.");
                continue;
            }

            System.out.print("Enter number of seats (1 to 20): ");
            int seats = sc.nextInt();

            System.out.print("Enter ticket category (1 for Student, 2 for Professional): ");
            int category = sc.nextInt();

            System.out.print("Early-bird discount? (Y/N): ");
            char earlyBird = sc.next().charAt(0);
            sc.nextLine(); // clear buffer

            if (seats < 1 || seats > 20) {
                System.out.println("Invalid seat count! Must be between 1 and 20.");
                continue;
            }

            if (category != 1 && category != 2) {
                System.out.println("Invalid category! Enter 1 or 2.");
                continue;
            }

            if (earlyBird != 'Y' && earlyBird != 'y' && earlyBird != 'N' && earlyBird != 'n') {
                System.out.println("Invalid Y/N input!");
                continue;
            }

            double pricePerSeat = (category == 1) ? 1200 : 2000;
            String catName = (category == 1) ? "Student" : "Professional";

            double subtotal = seats * pricePerSeat;

            double earlyDiscount = 0;
            if (earlyBird == 'Y' || earlyBird == 'y') {
                earlyDiscount = subtotal * 0.10;
            }

            double afterEarly = subtotal - earlyDiscount;

            double groupDiscount = 0;
            if (seats >= 5) {
                groupDiscount = afterEarly * 0.05;
            }

            double taxableAmount = afterEarly - groupDiscount;
            double gst = taxableAmount * 0.18;
            double totalPayable = taxableAmount + gst;

            System.out.println("\nINVOICE");
            System.out.println("Name: " + name);
            System.out.println("Category: " + catName);
            System.out.println("Seats: " + seats);
            System.out.println("Subtotal: " + subtotal);
            System.out.println("Early-Bird Discount: " + earlyDiscount);
            System.out.println("Group Discount: " + groupDiscount);
            System.out.println("Taxable Amount: " + taxableAmount);
            System.out.println("GST (18%): " + gst);
            System.out.println("Final Payable Amount: " + totalPayable);
            System.out.println("");
        }

        sc.close();
    }
}