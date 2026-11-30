package uz.pdp.facade;

import org.springframework.stereotype.Service;

// 3-yechim (eng to'g'risi): ikkala servisni boshqaruvchi uchinchi klass.
// Bog'liqlik yo'nalishi bir tomonlama: Facade -> OrderService, Facade -> PaymentService. Aylana yo'q.
@Service
public class OrderPaymentFacade {
    private final OrderService orderService;
    private final PaymentService paymentService;

    public OrderPaymentFacade(OrderService orderService, PaymentService paymentService) {
        this.orderService = orderService;
        this.paymentService = paymentService;
    }

    public void checkout(String item) {
        orderService.createOrder(item);
        if (paymentService.pay(item)) {
            orderService.confirm(item);
        }
    }
}
