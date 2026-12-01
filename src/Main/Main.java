package Main;
import Adapter.*;
import Decorator.*;
import Facade.*;
public class Main {
    public static void main(String[] args) {
        System.out.println("=========TEST=========");
        demoAdapter();
        demoDecorator();
        demoFacade();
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

    private static void demoFacade(){
        System.out.println("\n===Facade===");
        OrderFacade orderFacade = new OrderFacade();
        orderFacade.createOrder();
    }
}
