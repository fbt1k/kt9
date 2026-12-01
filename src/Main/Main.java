package Main;
import Adapter.*;
import Decorator.*;
public class Main {
    public static void main(String[] args) {
        System.out.println("=========TEST=========");
        demoAdapter();
        demoDecorator();
    }

    private static void demoAdapter(){
        System.out.println("\n===Adapter===");
        ForeiginPayment foreg = new ForeiginPayment();
        Payment payment = new PaymentAdapter(foreg);
        
        payment.pay(100);
    }

    private static void demoDecorator(){
        System.out.println("\n===Decorator===");
        Notifier notifier = new EmailNotifier();
            
        notifier = new SmsDecorator(notifier);
        notifier = new TgDecorator(notifier);

        notifier.send("ваш заказ готов");
    }
}
