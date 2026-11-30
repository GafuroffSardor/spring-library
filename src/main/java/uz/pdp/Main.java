package uz.pdp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import uz.pdp.facade.OrderPaymentFacade;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== 0) Muammo: ikkala tomonda constructor injection =====");
        try (var ctx = new AnnotationConfigApplicationContext("uz.pdp.problem")) {
            System.out.println("Context ko'tarildi (bo'lmasligi kerak edi)");
        } catch (Exception e) {
            System.out.println("XATO: " + e.getClass().getName());
            System.out.println(e.getMessage());
        }

        System.out.println("\n===== 1) Yechim: @Lazy (injection nuqtasida) =====");
        try (var ctx = new AnnotationConfigApplicationContext("uz.pdp.lazy")) {
            var payment = ctx.getBean(uz.pdp.lazy.PaymentService.class);
            var order = ctx.getBean(uz.pdp.lazy.OrderService.class);
            System.out.println("Konteynerdagi haqiqiy OrderService klassi: " + order.getClass().getName());
            System.out.println("PaymentService ichidagi obyekt proxy'mi? "
                    + (payment.getOrderService() != order));
            order.placeOrder("Noutbuk");
        }

        System.out.println("\n===== 2) Yechim: setter injection =====");
        try (var ctx = new AnnotationConfigApplicationContext("uz.pdp.setter")) {
            ctx.getBean(uz.pdp.setter.OrderService.class).placeOrder("Telefon");
        }

        System.out.println("\n===== 3) Eng to'g'ri yechim: OrderPaymentFacade =====");
        try (var ctx = new AnnotationConfigApplicationContext("uz.pdp.facade")) {
            ctx.getBean(OrderPaymentFacade.class).checkout("Kitob");
        }
    }
}
