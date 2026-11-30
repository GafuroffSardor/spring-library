package uz.pdp.repository;

import uz.pdp.model.Book;

import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    private final List<Book> books = new ArrayList<>();

    public List<Book> findAll() {
        return List.copyOf(books);
    }

    public void save(Book book) {
        books.add(book);
    }
}
