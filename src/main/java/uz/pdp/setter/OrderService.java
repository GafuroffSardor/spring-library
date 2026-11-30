package uz.pdp.setter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// 2-yechim: setter injection — obyekt avval (bo'sh konstruktor bilan) yaratiladi,
// bog'liqlik keyin setter orqali beriladi
@Service
public class OrderService {
    private PaymentService paymentService;

    @Autowired
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("OrderService.setPaymentService -> " + paymentService.getClass().getName());
    }

    public void placeOrder(String item) {
        System.out.println("Buyurtma: " + item);
        paymentService.pay(item);
    }

    public void confirm(String item) {
        System.out.println("Buyurtma tasdiqlandi: " + item);
    }
}
