package uz.pdp;

// Spring annotatsiyalarisiz — init/destroy XML yoki @Bean orqali ulanadi
public class DatabaseConnection {
    private String url;

    public DatabaseConnection() {
        System.out.println("  1. Konstruktor: DatabaseConnection yaratildi (id=" + System.identityHashCode(this) + ")");
    }

    public void setUrl(String url) {
        this.url = url;
        System.out.println("  2. Setter (DI): url = " + url);
    }

    public void open() {
        System.out.println("  3. init  -> Ulanish ochildi: " + url);
    }

    public void query(String sql) {
        System.out.println("  4. ishlash -> " + sql);
    }

    public void close() {
        System.out.println("  5. destroy -> Ulanish yopildi: " + url);
    }
}
