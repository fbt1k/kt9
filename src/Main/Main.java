package Main;
import Adapter.*;
import Composite.*;
import Decorator.*;
import Facade.*;
import Proxy.*;
public class Main {
    public static void main(String[] args) {
        System.out.println("=========TEST=========");
        demoAdapter();
        demoDecorator();
        demoFacade();
        demoComposite();
        demoProxy();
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

    private static void demoComposite(){
        System.out.println("\n===Composite===");

        File file1 = new File("file1.txt", 10);
        File file2 = new File("file2.txt", 20);


        Folder anapa2010 = new Folder("Anapa2010");
        Folder secretvideo = new Folder("серетное видео");

        anapa2010.add(file1);
        anapa2010.add(secretvideo);
        secretvideo.add(file2);
        
        System.out.println(anapa2010.getSize());
    }
        
    private static void demoProxy(){
        System.out.println("\n===Proxy===");
        Image image = new ImgaeProxy("test.jpg");
        
        image.Display();
    }
}
