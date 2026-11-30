package uz.pdp.service;

import org.springframework.stereotype.Component;
import uz.pdp.model.Book;
import uz.pdp.repository.BookRepository;

@Component
public class BookService {
    private final BookRepository bookRepository;
    private final NotificationService notificationService;

    // Yagona konstruktor bo'lgani uchun Spring uni avtomatik ishlatadi (@Autowired shart emas)
    public BookService(BookRepository bookRepository, NotificationService notificationService) {
        this.bookRepository = bookRepository;
        this.notificationService = notificationService;
    }

    public void addBook(Book book) {
        bookRepository.save(book);
        notificationService.notify("Kitob qo'shildi: " + book.getTitle());
    }

    public void printAll() {
        System.out.println("=== Kutubxonadagi kitoblar ===");
        bookRepository.findAll().forEach(System.out::println);
    }
}
