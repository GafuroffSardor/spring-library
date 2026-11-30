package uz.pdp.setter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// 2-yechim: setter injection — obyekt avval yaratiladi, bog'liqlik keyin beriladi
@Service
public class PaymentService {
    private OrderService orderService;

    @Autowired
    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
        System.out.println("PaymentService.setOrderService -> " + orderService.getClass().getName());
    }

    public void pay(String item) {
        System.out.println("To'lov: " + item);
        orderService.confirm(item);
    }
}
