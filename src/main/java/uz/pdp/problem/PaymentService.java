package uz.pdp.problem;

import org.springframework.stereotype.Service;

// MUAMMO: PaymentService -> OrderService (constructor)
@Service
public class PaymentService {
    private final OrderService orderService;

    public PaymentService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void pay(String item) {
        System.out.println("To'lov: " + item);
    }
}
