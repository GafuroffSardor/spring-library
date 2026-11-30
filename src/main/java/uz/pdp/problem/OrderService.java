package uz.pdp.problem;

import org.springframework.stereotype.Service;

// MUAMMO: OrderService -> PaymentService (constructor)
@Service
public class OrderService {
    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder(String item) {
        System.out.println("Buyurtma: " + item);
        paymentService.pay(item);
    }
}
