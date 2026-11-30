package uz.pdp.service;

import org.springframework.stereotype.Component;

@Component
public class NotificationService {
    public void notify(String msg) {
        System.out.println("[NOTIFY] " + msg);
    }
}
