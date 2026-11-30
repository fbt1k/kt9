package Adapter;

public class PaymentAdapter  implements Payment{
    private ForeiginPayment payment;

    public PaymentAdapter(ForeiginPayment payment){
        this.payment = payment;
    }
    
    @Override 
    public void pay(int amount ){
        payment.makePayment(amount);
    }
}
