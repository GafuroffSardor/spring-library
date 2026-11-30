package uz.pdp.service;

public class ReportService {

    public ReportService() {
        System.out.println("  >> ReportService yaratildi (2 sekund yuklanmoqda...)");
        try {
            Thread.sleep(2000); // "og'ir" yuklanish imitatsiyasi
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String generate() {
        return "Hisobot tayyor";
    }
}
