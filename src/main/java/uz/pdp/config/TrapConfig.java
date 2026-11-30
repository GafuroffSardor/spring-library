package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import uz.pdp.service.Dashboard;
import uz.pdp.service.ReportService;

// Tuzoq: ReportService @Lazy, lekin eager Dashboard unga constructor orqali bog'liq
@Configuration
public class TrapConfig {

    @Bean
    @Lazy
    public ReportService reportService() {
        return new ReportService();
    }

    @Bean
    public Dashboard dashboard(ReportService reportService) {
        return new Dashboard(reportService);
    }
}
