package uz.pdp.lazy;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

// 1-yechim: injection nuqtasida @Lazy — haqiqiy OrderService o'rniga proxy keladi
@Service
public class PaymentService {
    private final OrderService orderService;

    public PaymentService(@Lazy OrderService orderService) {
        this.orderService = orderService;
        System.out.println("PaymentService ga inject qilingan klass: " + orderService.getClass().getName());
    }

    public OrderService getOrderService() {
        return orderService;
    }

    public void pay(String item) {
        System.out.println("To'lov: " + item);
        orderService.confirm(item); // shu yerda proxy haqiqiy OrderService ga murojaat qiladi
    }
}
