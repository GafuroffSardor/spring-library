package uz.pdp.service;

// Oddiy (eager) bean, ReportService ga constructor orqali bog'liq — "tuzoq" uchun
public class Dashboard {
    private final ReportService reportService;

    public Dashboard(ReportService reportService) {
        this.reportService = reportService;
        System.out.println("  >> Dashboard yaratildi, inject qilingan klass: " + reportService.getClass().getName());
    }

    public void show() {
        System.out.println("  Dashboard: " + reportService.generate());
    }
}
