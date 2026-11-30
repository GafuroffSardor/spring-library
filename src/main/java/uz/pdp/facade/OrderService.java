package uz.pdp.facade;

import org.springframework.stereotype.Service;

// Faqat buyurtma logikasi — PaymentService haqida hech narsa bilmaydi
@Service
public class OrderService {

    public void createOrder(String item) {
        System.out.println("Buyurtma yaratildi: " + item);
    }

    public void confirm(String item) {
        System.out.println("Buyurtma tasdiqlandi: " + item);
    }
}
