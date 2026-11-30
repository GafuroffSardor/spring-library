package uz.pdp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import uz.pdp.config.ScopeConfig;

public class Main {
    public static void main(String[] args) {
        System.out.println("########## Java config ##########");
        try (var ctx = new AnnotationConfigApplicationContext(ScopeConfig.class)) {
            check(ctx, "singletonCounter");
            check(ctx, "prototypeCounter");
        }

        System.out.println("\n########## XML config ##########");
        try (var ctx = new ClassPathXmlApplicationContext("scopes.xml")) {
            check(ctx, "singletonCounter");
            check(ctx, "prototypeCounter");
        }
    }

    private static void check(ApplicationContext ctx, String beanName) {
        Counter first = ctx.getBean(beanName, Counter.class);
        Counter second = ctx.getBean(beanName, Counter.class);

        first.increment(); // faqat birinchisida chaqiramiz

        System.out.println("--- " + beanName + " ---");
        System.out.println("first.count  = " + first.getCount());
        System.out.println("second.count = " + second.getCount());
        System.out.println("first  identityHashCode = " + System.identityHashCode(first));
        System.out.println("second identityHashCode = " + System.identityHashCode(second));
        System.out.println("first == second ? " + (first == second));
    }
}
