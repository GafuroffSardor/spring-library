package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import uz.pdp.service.CacheService;
import uz.pdp.service.ReportService;

// 2-holat: faqat ReportService @Lazy
@Configuration
public class LazyReportConfig {

    @Bean
    @Lazy
    public ReportService reportService() {
        return new ReportService();
    }

    @Bean
    public CacheService cacheService() {
        return new CacheService();
    }
}
