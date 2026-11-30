package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import uz.pdp.repository.BookRepository;
import uz.pdp.service.BookService;
import uz.pdp.service.NotificationService;

@Configuration
public class AppConfig {

    @Bean
    public BookRepository bookRepository() {
        return new BookRepository();
    }

    @Bean
    public NotificationService notificationService() {
        return new NotificationService();
    }

    @Bean
    public BookService bookService(BookRepository bookRepository, NotificationService notificationService) {
        return new BookService(bookRepository, notificationService);
    }
}
