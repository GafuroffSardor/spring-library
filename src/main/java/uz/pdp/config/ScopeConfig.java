package uz.pdp.config;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import uz.pdp.Counter;

@Configuration
public class ScopeConfig {

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON) // default, yozmasa ham bo'ladi
    public Counter singletonCounter() {
        return new Counter();
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public Counter prototypeCounter() {
        return new Counter();
    }
}
