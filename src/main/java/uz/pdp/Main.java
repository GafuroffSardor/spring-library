package uz.pdp;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import uz.pdp.model.Librarian;
import uz.pdp.model.Library;
import uz.pdp.model.Reader;

public class Main {
    public static void main(String[] args) {
        // Faqat main.xml yuklanadi, beans.xml esa <import> orqali ulanadi
        try (var ctx = new ClassPathXmlApplicationContext("main.xml")) {
            Library library = ctx.getBean(Library.class);
            Librarian librarian = ctx.getBean(Librarian.class);
            Reader reader = ctx.getBean(Reader.class);

            System.out.println(library);
            System.out.println(librarian);
            System.out.println(reader);
        }
    }
}
