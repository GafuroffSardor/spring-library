package uz.pdp.facade;

import org.springframework.stereotype.Service;

// Faqat to'lov logikasi — OrderService haqida hech narsa bilmaydi
@Service
public class PaymentService {

    public boolean pay(String item) {
        System.out.println("To'lov amalga oshirildi: " + item);
        return true;
    }
}
