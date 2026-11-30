# Vazifa 5 — Bean lifecycle (`hw-5-lifecycle`)

`DatabaseConnection`: konstruktor, `setUrl()` setter, `open()` → "Ulanish ochildi", `close()` → "Ulanish yopildi".
Har bir bosqichda `println` bor, shuning uchun tartibni konsolda ko'rish mumkin.

## Init/destroy ni ulashning 3 usuli

| Usul | Qayerda |
|------|---------|
| XML: `init-method="open"` / `destroy-method="close"` | `src/main/resources/lifecycle.xml` |
| Java config: `@Bean(initMethod = "open", destroyMethod = "close")` | `config/DbConfig.java` |
| Annotatsiya: `@PostConstruct` / `@PreDestroy` (`jakarta.annotation-api`) | `annotated/AnnotatedDatabaseConnection.java` |

## Tartib

Uchala usulda ham bir xil:

```
1. Konstruktor: DatabaseConnection yaratildi
2. Setter (DI): url = jdbc:postgresql://localhost:5432/xml_db
3. init  -> Ulanish ochildi
4. ishlash -> SELECT * FROM books
5. destroy -> Ulanish yopildi        <- faqat context.close() da
```

**konstruktor → setter (DI) → init → ishlash → destroy.**
Init metodi barcha bog'liqliklar inject qilingandan **keyin** chaqiriladi — shuning uchun `open()` ichida `url` allaqachon tayyor.
(Java config'da setterni `@Bean` metodining o'zi chaqiradi, Spring esa `initMethod` ni metod obyektni qaytargandan keyin chaqiradi — tartib baribir saqlanadi.)

## `context.close()` chaqirilmasa destroy ishlaydimi?

**Yo'q.** 4-holatda context yopilmadi — "Ulanish yopildi" umuman chiqmadi, hatto dastur tugaganda ham.
Destroy callback'lar faqat `close()` (yoki `try-with-resources`) paytida chaqiriladi. JVM shunchaki to'xtasa, Spring bundan bexabar qoladi
va resurslar (ulanishlar, fayllar) to'g'ri yopilmaydi.

Yechim — `context.registerShutdownHook()` (6-holat): JVM to'xtayotganda Spring o'zi `close()` chaqiradi, shuning uchun
"Ulanish yopildi" `main()` tugagandan keyin chiqadi.

## Prototype bean — destroy chaqiriladimi?

**Yo'q.** 5-holatda (`scope="prototype"`) konstruktor, setter va `init` ishladi, lekin `context.close()` dan keyin ham destroy chaqirilmadi.

Sababi: Spring prototype bean'ni yaratib, sozlab (DI + init) mijozga **topshiradi** va keyin unga havolani saqlamaydi.
Konteyner bunday obyektlarni kuzatmaydi, demak ularni yo'q qilishni ham bilmaydi. Prototype bean'ning resurslarini
tozalash — uni olgan kodning (mijozning) vazifasi, masalan `connection.close()` ni o'zi chaqirishi kerak.
