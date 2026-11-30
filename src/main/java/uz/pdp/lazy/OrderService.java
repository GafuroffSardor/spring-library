package uz.pdp.lazy;

import org.springframework.stereotype.Service;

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

    public void confirm(String item) {
        System.out.println("Buyurtma tasdiqlandi: " + item);
    }
}
