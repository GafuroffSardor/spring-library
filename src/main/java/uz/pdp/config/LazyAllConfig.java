package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import uz.pdp.service.CacheService;
import uz.pdp.service.ReportService;

// 3-holat: butun @Configuration klass @Lazy — ichidagi barcha @Bean lar lazy
@Configuration
@Lazy
public class LazyAllConfig {

    @Bean
    public ReportService reportService() {
        return new ReportService();
    }

    @Bean
    public CacheService cacheService() {
        return new CacheService();
    }
}
