# Vazifa 3 — Scope'larni isbotlash (`hw-3-scopes`)

`Counter` klassi ikki marta ro'yxatdan o'tkazilgan:

| Bean | Java config | XML |
|------|-------------|-----|
| `singletonCounter` | `@Scope("singleton")` | `scope="singleton"` |
| `prototypeCounter` | `@Scope("prototype")` | `scope="prototype"` |

`Main` har bir bean uchun ikki marta `getBean(...)` qiladi, **faqat birinchisida** `increment()` chaqiradi va ikkinchisining `count` qiymatini chiqaradi.

## Natija (Java config va XML bir xil natija beradi)

```
--- singletonCounter ---
first.count  = 1
second.count = 1
first  identityHashCode = 232307208
second identityHashCode = 232307208
first == second ? true
--- prototypeCounter ---
first.count  = 1
second.count = 0
first  identityHashCode = 1549725679
second identityHashCode = 371800738
first == second ? false
```

(`identityHashCode` raqamlari har ishga tushirishda boshqacha bo'ladi, lekin bir xil/har xilligi o'zgarmaydi.)

## Tushuntirish

**Singleton** — Spring konteyner bean'ni **bitta** marta yaratadi va har `getBean()` da o'sha obyektni qaytaradi.
Shuning uchun `identityHashCode` bir xil, `first == second` → `true`, va birinchisida qilingan
`increment()` ikkinchisida ham ko'rinadi (`second.count = 1`) — chunki bu aslida bitta obyekt.

**Prototype** — har `getBean()` (yoki har injection) da **yangi** obyekt yaratiladi.
`identityHashCode` har xil, `first == second` → `false`, ikkinchi obyekt o'z holatiga ega (`second.count = 0`).

### Qachon singleton xavfli?

Singleton bean butun ilova bo'ylab **umumiy (shared)** bo'ladi. Agar unda o'zgaruvchan holat (mutable state) saqlansa:

- Ko'p oqimli (multi-thread) muhitda — masalan, web-ilovada har bir so'rov alohida thread'da — bir nechta thread bir vaqtda
  `count++` qilsa, **race condition** yuz beradi (qiymatlar yo'qoladi, natija noto'g'ri).
- Bir foydalanuvchining ma'lumoti (savat, forma, joriy user) boshqa foydalanuvchiga "oqib" o'tishi mumkin.

Shuning uchun singleton'lar **stateless** bo'lishi kerak: service, repository, DAO, konfiguratsiya obyektlari —
ular faqat bog'liqliklarni (boshqa bean'larni) va o'zgarmas sozlamalarni saqlaydi.
Agar holat baribir kerak bo'lsa — `AtomicInteger`, `synchronized`, `ConcurrentHashMap` kabi thread-safe vositalar ishlatiladi.

### Qachon prototype kerak?

- Har bir foydalanuvchi uchun **alohida holat** kerak bo'lganda (masalan, savat, hisoblagich, builder, forma obyekti).
- Obyekt **thread-safe emas** va uni bo'lishib ishlatib bo'lmaganda.
- Har safar "toza" (yangi) obyekt kerak bo'lganda.

Eslatma: Spring prototype bean'ni yaratadi-yu, lekin keyin uni **boshqarmaydi** — `destroy` callback chaqirilmaydi
(5-vazifaga qarang). Shuningdek, prototype bean'ni singleton'ga oddiy inject qilinsa, u bir marta inject bo'ladi va
singleton ichida amalda "bitta" bo'lib qoladi — har safar yangisi kerak bo'lsa `ObjectProvider` / lookup method ishlatiladi.
