package uz.pdp.service;

import uz.pdp.model.Book;
import uz.pdp.repository.BookRepository;

public class BookService {
    private final BookRepository bookRepository;
    private final NotificationService notificationService;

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
