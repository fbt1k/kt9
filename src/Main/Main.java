package Main;
import Adapter.*;
public class Main {
    public static void main(String[] args) {
        System.out.println("===TEST===");
        demoAdapter();
    }

    private static void demoAdapter(){
        ForeiginPayment foreg = new ForeiginPayment();
        Payment payment = new PaymentAdapter(foreg);
        payment.pay(100);
    }
}
