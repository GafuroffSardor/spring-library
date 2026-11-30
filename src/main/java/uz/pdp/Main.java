package uz.pdp;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import uz.pdp.config.EagerConfig;
import uz.pdp.config.LazyAllConfig;
import uz.pdp.config.LazyReportConfig;
import uz.pdp.config.TrapConfig;
import uz.pdp.config.TrapFixedConfig;
import uz.pdp.service.Dashboard;
import uz.pdp.service.ReportService;

import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        System.out.println("################ Java config ################");
        measure("1) Hamma bean eager", () -> new AnnotationConfigApplicationContext(EagerConfig.class));
        measure("2) ReportService @Lazy", () -> new AnnotationConfigApplicationContext(LazyReportConfig.class));
        measure("3) @Configuration klass @Lazy", () -> new AnnotationConfigApplicationContext(LazyAllConfig.class));

        System.out.println("\n################ XML config ################");
        measure("1) eager.xml", () -> new ClassPathXmlApplicationContext("eager.xml"));
        measure("2) lazy-init=\"true\"", () -> new ClassPathXmlApplicationContext("lazy-report.xml"));
        measure("3) default-lazy-init=\"true\"", () -> new ClassPathXmlApplicationContext("lazy-all.xml"));

        System.out.println("\n################ Tuzoq ################");
        trap("A) @Lazy bean -> eager bean'ga constructor injection", TrapConfig.class);
        trap("B) Injection nuqtasida ham @Lazy", TrapFixedConfig.class);
    }

    private static void measure(String title, Supplier<ConfigurableApplicationContext> factory) {
        System.out.println("\n=== " + title + " ===");
        long start = System.currentTimeMillis();
        var ctx = factory.get();
        System.out.println("Context: " + (System.currentTimeMillis() - start) + " ms");

        System.out.println("getBean(ReportService) chaqirilmoqda...");
        start = System.currentTimeMillis();
        ctx.getBean(ReportService.class);
        System.out.println("getBean: " + (System.currentTimeMillis() - start) + " ms");
        ctx.close();
    }

    private static void trap(String title, Class<?> config) {
        System.out.println("\n=== " + title + " ===");
        long start = System.currentTimeMillis();
        var ctx = new AnnotationConfigApplicationContext(config);
        System.out.println("Context: " + (System.currentTimeMillis() - start) + " ms");

        System.out.println("dashboard.show() chaqirilmoqda...");
        start = System.currentTimeMillis();
        ctx.getBean(Dashboard.class).show();
        System.out.println("show(): " + (System.currentTimeMillis() - start) + " ms");
        ctx.close();
    }
}
