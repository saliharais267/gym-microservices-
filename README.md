# gym-microservices-
Mini-projet Microservices - Gestion de salle de sport
# Gym Management System (Microservices)

نظام إدارة قاعة رياضية مبني بمعمارية الخدمات المصغرة (Java 21، Spring Boot 4.x، Maven، Eureka).

## الخدمات والمنافذ
- `eureka-server`: 8761 (سجل الخدمات)
- `client-service`: 8081 (إدارة المنخرطين)
- `subscription-service`: 8082 (إدارة الاشتراكات)
- `coach-service`: 8083 (إدارة المدربين والحصص)
- `api-gateway`: 8080 (نقطة الدخول الموحدة)

## توزيع الأدوار
- **Saliha:** `eureka-server` و `client-service` وتنسيق المستودع.
- **Rima:** `subscription-service` والربط مع `client-service`.
- **Chourouk:** `coach-service` و `api-gateway`.

## ترتيب التشغيل
1. تشغيل `eureka-server` ثم التحقق من `http://localhost:8761`
2. تشغيل `client-service`، `subscription-service`، و `coach-service`
3. تشغيل `api-gateway` والاختبار عبر `http://localhost:8080`