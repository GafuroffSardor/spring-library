package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import uz.pdp.service.Dashboard;
import uz.pdp.service.ReportService;

// Yechim: injection nuqtasiga ham @Lazy — Spring haqiqiy obyekt o'rniga proxy inject qiladi
@Configuration
public class TrapFixedConfig {

    @Bean
    @Lazy
    public ReportService reportService() {
        return new ReportService();
    }

    @Bean
    public Dashboard dashboard(@Lazy ReportService reportService) {
        return new Dashboard(reportService);
    }
}
