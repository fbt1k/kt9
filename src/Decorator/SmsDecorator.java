package Decorator;

public class SmsDecorator implements Notifier {
    private Notifier notifier;

    public SmsDecorator(Notifier notifier) {
        this.notifier = notifier;
    }

    @Override
    public void send(String message) {
        notifier.send(message);
        System.out.println("sms: " + message);
    }
    
}
