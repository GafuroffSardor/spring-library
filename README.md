# Vazifa 4 — Lazy vs Eager (`hw-4-lazy`)

- `ReportService` — konstruktorda `"ReportService yaratildi"` chiqaradi va `Thread.sleep(2000)` qiladi ("og'ir" bean).
- `CacheService` — konstruktorda `"CacheService yaratildi"` chiqaradi.
- `Main` har bir holat uchun context yaratilish vaqtini, keyin birinchi `getBean(ReportService.class)` vaqtini o'lchaydi.

## Natijalar

| # | Holat | Konfiguratsiya | Context (ms) | Birinchi `getBean` (ms) |
|---|-------|----------------|-------------:|------------------------:|
| 1 | Hamma bean eager | `EagerConfig` | ~2546 | 0 |
| 2 | Faqat `ReportService` ga `@Lazy` | `LazyReportConfig` | ~48 | ~2007 |
| 3 | Butun `@Configuration` klassga `@Lazy` | `LazyAllConfig` | ~43 | ~2004 |
| 1 | Hamma bean eager | `eager.xml` | ~2116 | 0 |
| 2 | `lazy-init="true"` | `lazy-report.xml` | ~53 | ~2000 |
| 3 | `<beans default-lazy-init="true">` | `lazy-all.xml` | ~48 | ~2001 |

(1-holatdagi qo'shimcha ~500 ms — JVM/Spring klasslarining birinchi marta yuklanishi.)

**Xulosa:**
- **Eager** (default) — barcha singleton bean'lar context `refresh()` paytida yaratiladi. Ilova sekin ishga tushadi,
  lekin konfiguratsiya xatolari darhol aniqlanadi va keyin `getBean` bir zumda ishlaydi.
- **Lazy** — bean birinchi marta so'ralganda (`getBean` yoki injection) yaratiladi. Context tez ko'tariladi,
  "og'irlik" esa birinchi foydalanish paytiga ko'chadi.
- 2-holatda `CacheService` baribir darhol yaratiladi, 3-holatda (`@Lazy` klassda / `default-lazy-init`) hech biri yaratilmaydi.

## Tuzoq: `@Lazy` bean'ni eager bean'ga constructor orqali inject qilish

`TrapConfig`: `ReportService` — `@Lazy`, `Dashboard` — oddiy eager bean, `ReportService` ni konstruktor orqali oladi.

```
=== A) @Lazy bean -> eager bean'ga constructor injection ===
  >> ReportService yaratildi (2 sekund yuklanmoqda...)
  >> Dashboard yaratildi, inject qilingan klass: uz.pdp.service.ReportService
Context: 2056 ms
```

**`@Lazy` ishlamadi.** Sababi: `Dashboard` eager, u context ishga tushganda yaratiladi. Uni yaratish uchun Spring
konstruktorga **haqiqiy** `ReportService` obyektini berishi shart — shuning uchun `ReportService` ham darhol yaratiladi.
Bean ustidagi `@Lazy` faqat "o'zim hech kimga kerak bo'lmagunimcha yaratilmayman" degani; eager bean unga
bog'liq bo'lsa, u kerak bo'lib qoladi.

`TrapFixedConfig`: injection nuqtasiga ham `@Lazy` qo'yildi — `dashboard(@Lazy ReportService reportService)`.

```
=== B) Injection nuqtasida ham @Lazy ===
  >> Dashboard yaratildi, inject qilingan klass: uz.pdp.service.ReportService$$SpringCGLIB$$0
Context: 52 ms
dashboard.show() chaqirilmoqda...
  >> ReportService yaratildi (2 sekund yuklanmoqda...)
```

Endi Spring haqiqiy obyekt o'rniga **lazy-resolution proxy** (`ReportService$$SpringCGLIB$$0`) inject qiladi.
Haqiqiy `ReportService` faqat proxy'ning metodi birinchi marta chaqirilganda (`show()` → `generate()`) yaratiladi.
