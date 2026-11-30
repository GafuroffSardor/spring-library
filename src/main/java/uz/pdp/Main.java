package uz.pdp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import uz.pdp.annotated.AnnotatedDatabaseConnection;
import uz.pdp.config.DbConfig;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== 1) XML: init-method / destroy-method =====");
        var xmlCtx = new ClassPathXmlApplicationContext("lifecycle.xml");
        xmlCtx.getBean(DatabaseConnection.class).query("SELECT * FROM books");
        xmlCtx.close();

        System.out.println("\n===== 2) Java config: @Bean(initMethod, destroyMethod) =====");
        var javaCtx = new AnnotationConfigApplicationContext(DbConfig.class);
        javaCtx.getBean(DatabaseConnection.class).query("SELECT * FROM books");
        javaCtx.close();

        System.out.println("\n===== 3) Annotatsiya: @PostConstruct / @PreDestroy =====");
        var annCtx = new AnnotationConfigApplicationContext(AnnotatedDatabaseConnection.class);
        annCtx.getBean(AnnotatedDatabaseConnection.class).query("SELECT * FROM books");
        annCtx.close();

        System.out.println("\n===== 4) context.close() chaqirilmasa =====");
        var notClosedCtx = new ClassPathXmlApplicationContext("lifecycle.xml");
        notClosedCtx.getBean(DatabaseConnection.class).query("SELECT 1");
        System.out.println("  (close() chaqirilmadi -> 'Ulanish yopildi' chiqmadi)");

        System.out.println("\n===== 5) Prototype bean: destroy chaqiriladimi? =====");
        var protoCtx = new ClassPathXmlApplicationContext("lifecycle-prototype.xml");
        protoCtx.getBean(DatabaseConnection.class).query("SELECT 2");
        System.out.println("  context.close() chaqirilmoqda...");
        protoCtx.close();
        System.out.println("  (prototype uchun destroy chaqirilmadi)");

        System.out.println("\n===== 6) close() o'rniga registerShutdownHook() =====");
        var hookCtx = new AnnotationConfigApplicationContext(DbConfig.class);
        hookCtx.registerShutdownHook(); // JVM to'xtaganda context avtomatik yopiladi
        hookCtx.getBean(DatabaseConnection.class).query("SELECT 3");
        System.out.println("  main() tugadi, JVM to'xtamoqda...");
    }
}
