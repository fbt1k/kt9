package Decorator;

public class TgDecorator implements Notifier{
    private Notifier notifier;

    public TgDecorator(Notifier notifier){
        this.notifier = notifier;

    }
    @Override 
    public void send(String message) {
        notifier.send(message);
        System.out.println("tg: " + message);
    }
}
