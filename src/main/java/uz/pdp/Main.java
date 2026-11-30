package uz.pdp;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import uz.pdp.model.Book;
import uz.pdp.service.BookService;

public class Main {
    public static void main(String[] args) {
        try (var ctx = new ClassPathXmlApplicationContext("applicationContext.xml")) {
            BookService bookService = ctx.getBean(BookService.class);

            bookService.addBook(new Book("O'tkan kunlar", "Abdulla Qodiriy", 1926));
            bookService.addBook(new Book("Sariq devni minib", "Xudoyberdi To'xtaboyev", 1968));
            bookService.addBook(new Book("Clean Code", "Robert C. Martin", 2008));

            bookService.printAll();
        }
    }
}
