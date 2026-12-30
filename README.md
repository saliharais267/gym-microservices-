# Gym Management System (Microservices)

نظام إدارة قاعة رياضية مبني بمعمارية الخدمات المصغرة (Java 21، Spring Boot 4.x، Maven، Eureka).

- **المستودع الرسمي:** https://github.com/saliharais267/gym-microservices-.git
- **دعوات الفريق على GitHub:** https://github.com/saliharais267/gym-microservices-/invitations

## الخدمات والمنافذ والروابط
- **Eureka Server (المنفذ 8761):** http://localhost:8761
- **Client Service (المنفذ 8081):**
  - كل المنخرطين: http://localhost:8081/clients
  - منخرط بالمعرف: http://localhost:8081/clients/{id}
- **Subscription Service (المنفذ 8082):**
  - كل الاشتراكات: http://localhost:8082/subscriptions
  - اشتراكات منخرط: http://localhost:8082/subscriptions/client/{clientId}
- **Coach Service (المنفذ 8083):**
  - كل المدربين/الحصص: http://localhost:8083/coaches
  - مدرب/حصة بالمعرف: http://localhost:8083/coaches/{id}
- **API Gateway (المنفذ 8080):**
  - عبر البوابة: http://localhost:8080/clients ، http://localhost:8080/subscriptions ، http://localhost:8080/coaches

## توزيع الأدوار
- **Saliha:** `eureka-server` و `client-service` وتنسيق المستودع.
- **Rima (`siaghirima`):** `subscription-service` والربط مع `client-service`.
- **Chourouk (`Chourouk`):** `coach-service` و `api-gateway`.

## ترتيب التشغيل
1. تشغيل `eureka-server` والتأكد من لوحة التحكم على http://localhost:8761
2. تشغيل `client-service`، `subscription-service`، و `coach-service`
3. تشغيل `api-gateway` والتأكد أن كل الخدمات بحالة `UP`