package Facade;

import Facade.subsystems.*;

public class OrderFacade {
    private Inventory inventory = new Inventory();
    private PaymentService paymentService = new PaymentService();
    private OrderRepository orderRepository = new OrderRepository();
    private NotificationService notificationService = new NotificationService();

    public void createOrder() {
        inventory.check();
        paymentService.processPayment();
        orderRepository.save();
        notificationService.sendNoti();
    }
}
