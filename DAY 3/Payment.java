public class Payment {
    void pay(double amount) {
        System.out.println("generic payment= " + amount);
    }
}

class CardPayment extends Payment{ 
    void pay(double amount) {
        System.out.println("paid by card: " + amount);
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Payment payment;
        payment = new CardPayment();
        payment.pay(1500);
          
    }
}