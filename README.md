# Vazifa 6 — Circular dependency (`hw-6-circular`)

Har bir holat alohida paketda, `Main` ularni ketma-ket `AnnotationConfigApplicationContext("<paket>")` bilan ishga tushiradi:

| Paket | Holat |
|-------|-------|
| `uz.pdp.problem` | `OrderService` ↔ `PaymentService`, ikkalasi constructor injection → **xato** |
| `uz.pdp.lazy` | 1-yechim: injection nuqtasida `@Lazy` |
| `uz.pdp.setter` | 2-yechim: setter injection |
| `uz.pdp.facade` | 3-yechim (eng to'g'ri): `OrderPaymentFacade`, aylana umuman yo'q |

## Xato xabari

```
org.springframework.beans.factory.UnsatisfiedDependencyException:
Error creating bean with name 'orderService' defined in file [...\uz\pdp\problem\OrderService.class]:
Unsatisfied dependency expressed through constructor parameter 0:
Error creating bean with name 'paymentService' defined in file [...\uz\pdp\problem\PaymentService.class]:
Unsatisfied dependency expressed through constructor parameter 0:
Error creating bean with name 'orderService': Requested bean is currently in creation:
Is there an unresolvable circular reference or an asynchronous initialization dependency?

Caused by: org.springframework.beans.factory.BeanCurrentlyInCreationException:
Error creating bean with name 'orderService': Requested bean is currently in creation: ...
```

### O'zbek tilida tushuntirish

1. Spring `orderService` bean'ini yaratmoqchi. Uning konstruktoriga `PaymentService` kerak (*"constructor parameter 0"*),
   shuning uchun Spring `orderService` ni "yaratilmoqda" ro'yxatiga qo'shib, avval `paymentService` ni yaratishga o'tadi.
2. `paymentService` konstruktoriga esa `OrderService` kerak. Spring yana `orderService` ni so'raydi.
3. Lekin `orderService` hali **yaratilish jarayonida** — uning konstruktori hali chaqirilmagan, chunki u `paymentService` ni kutyapti.
   Spring buni ko'radi va `BeanCurrentlyInCreationException` tashlaydi:
   *"So'ralgan bean hozir yaratilmoqda. Hal qilib bo'lmaydigan aylanma bog'liqlik bormi?"*

Ya'ni: A ni yaratish uchun B kerak, B ni yaratish uchun A kerak — tuxum va tovuq muammosi.
Constructor injection'da obyekt bog'liqliklarsiz umuman mavjud bo'la olmaydi, shuning uchun Spring hech qaysi birini birinchi yarata olmaydi.

## 1-yechim: `@Lazy` injection nuqtasida

```java
public PaymentService(@Lazy OrderService orderService) { ... }
```

Natija:

```
PaymentService ga inject qilingan klass: uz.pdp.lazy.OrderService$$SpringCGLIB$$0
Konteynerdagi haqiqiy OrderService klassi: uz.pdp.lazy.OrderService
PaymentService ichidagi obyekt proxy'mi? true
```

**`@Lazy` qo'yganda inject qilingan obyektning klassi — `OrderService$$SpringCGLIB$$0`**, ya'ni Spring CGLIB yordamida
generatsiya qilgan `OrderService` ning **voris-proxy** klassi. Spring `PaymentService` ga haqiqiy `OrderService` o'rniga shu
"o'rinbosar"ni beradi, shuning uchun `orderService` ni darhol yaratish shart bo'lmaydi va aylana uziladi.
Proxy'ning birinchi metodi chaqirilganda (`orderService.confirm(...)`) u konteynerdan haqiqiy `OrderService` ni olib, chaqiruvni unga uzatadi.

## 2-yechim: setter injection

Ikkala servis ham bo'sh konstruktor bilan yaratiladi, bog'liqlik keyin `@Autowired` setter orqali beriladi:

```
PaymentService.setOrderService -> uz.pdp.setter.OrderService
OrderService.setPaymentService -> uz.pdp.setter.PaymentService
```

Spring avval `orderService` obyektini yaratadi (konstruktor) va uni **"erta havola"** (early reference, 3-darajali singleton cache)
sifatida saqlab qo'yadi. Keyin `paymentService` yaratilib, setteriga shu tayyor (lekin hali to'liq sozlanmagan) `orderService` beriladi.
Bu yerda proxy yo'q — inject qilingan klass oddiy `OrderService`.

> Eslatma: agar faqat `PaymentService` setter bo'lib, `OrderService` constructor injection'da qolsa — va Spring `orderService` ni
> birinchi yaratsa — xato baribir chiqadi, chunki `orderService` konstruktor ichida "osilib" qoladi va erta havola hali mavjud emas.
> Shuning uchun aylananing boshlanish nuqtasi setter bo'lishi kerak; eng ishonchlisi — ikkala tomonni ham setter qilish.
> (Spring Boot 2.6+ da circular reference umuman default holatda o'chirilgan.)

## 3-yechim (eng to'g'ri): dizaynni o'zgartirish — `OrderPaymentFacade`

`@Lazy` va setter — bu "yamoq". Circular dependency odatda klasslar vazifalari noto'g'ri taqsimlanganini bildiradi.
To'g'ri yechim — bog'liqlikni bir tomonlama qilish:

```
           OrderPaymentFacade
            /             \
   OrderService      PaymentService      (bir-biri haqida bilmaydi)
```

- `OrderService` — faqat buyurtma bilan ishlaydi.
- `PaymentService` — faqat to'lov bilan ishlaydi.
- `OrderPaymentFacade` — jarayonni boshqaradi: buyurtma yaratadi → to'laydi → tasdiqlaydi.

```
Buyurtma yaratildi: Kitob
To'lov amalga oshirildi: Kitob
Buyurtma tasdiqlandi: Kitob
```

Endi grafda aylana yo'q, ikkala servis ham constructor injection (immutable, `final` maydonlar) bilan qoladi, proxy va setter kerak emas.
