package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import uz.pdp.service.CacheService;
import uz.pdp.service.ReportService;

// 1-holat: hamma bean eager (default)
@Configuration
public class EagerConfig {

    @Bean
    public ReportService reportService() {
        return new ReportService();
    }

    @Bean
    public CacheService cacheService() {
        return new CacheService();
    }
}
