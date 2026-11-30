package uz.pdp.annotated;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// 3-usul: @PostConstruct / @PreDestroy
@Component
public class AnnotatedDatabaseConnection {
    private String url;

    public AnnotatedDatabaseConnection() {
        System.out.println("  1. Konstruktor: AnnotatedDatabaseConnection yaratildi");
    }

    @Value("jdbc:postgresql://localhost:5432/annotated_db")
    public void setUrl(String url) {
        this.url = url;
        System.out.println("  2. Setter (DI): url = " + url);
    }

    @PostConstruct
    public void open() {
        System.out.println("  3. @PostConstruct -> Ulanish ochildi: " + url);
    }

    public void query(String sql) {
        System.out.println("  4. ishlash -> " + sql);
    }

    @PreDestroy
    public void close() {
        System.out.println("  5. @PreDestroy -> Ulanish yopildi: " + url);
    }
}
