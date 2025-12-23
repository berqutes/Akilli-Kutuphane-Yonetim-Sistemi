# Akıllı Kütüphane Yönetim Sistemi (2025-2026)

Bu proje, modern kütüphane ihtiyaçlarını karşılamak amacıyla Spring Boot (Java) ve MySQL kullanılarak geliştirilmiş, tam kapsamlı bir otomasyon sistemidir. Proje, belirtilen ödev gereksinimlerinin tamamını karşılayacak şekilde katmanlı mimari yapısına uygun olarak tasarlanmıştır.

## Proje Hakkında
Bu sistem, kütüphane envanterinin yönetimi, kullanıcı takibi, ödünç/iade işlemleri ve otomatik ceza hesaplama süreçlerini dijitalleştirmektedir. Güvenlik, veri bütünlüğü ve kullanıcı deneyimi ön planda tutulmuştur.

## Proje Özellikleri ve Teknik Detaylar

Aşağıdaki maddeler, proje gereksinim dokümanında belirtilen isterlere göre geliştirilmiştir:

### 1. Backend ve Mimari
* **Katmanlı Mimari:** Proje; Entity, Repository, Service ve Controller katmanlarına ayrılarak SOLID prensiplerine uygun geliştirilmiştir.
* **REST API:** Tüm işlemler (CRUD) RESTful servisler aracılığıyla yönetilmektedir.
* **Güvenlik:** Spring Security ve JWT (JSON Web Token) tabanlı kimlik doğrulama sistemi entegre edilmiştir.

### 2. Veritabanı Yönetimi (MySQL)
* **İlişkisel Tasarım:** Kitaplar, Kullanıcılar, Ödünç İşlemleri ve Puanlar arasında One-to-Many ve Many-to-One ilişkiler kurulmuştur.
* **Trigger (Tetikleyici):** Veri güvenliği için, silinen kitapları otomatik olarak "silinen_kitaplar_log" tablosuna yedekleyen tetikleyici mekanizması yazılmıştır.
* **Stored Procedure (Saklı Yordam):** Kullanıcıların kütüphane kullanım özetini (karne) tek sorguda getiren "sp_kullanici_karnesi" prosedürü tanımlanmıştır.

### 3. Otomasyon ve Entegrasyonlar
* **E-Posta Bildirim Sistemi:**
    * Kayıt olan kullanıcılara otomatik "Hoş Geldin" maili gönderilmektedir.
    * Kitap iadesi sırasında gecikme tespit edilirse, ceza tutarı hesaplanarak kullanıcıya otomatik olarak SMTP üzerinden "Gecikme Cezası Bildirimi" maili gönderilmektedir.
* **QR Kod Sistemi:** Her kitap için Google arama motoru entegreli, dinamik QR kod üreten Dijital Kimlik sistemi panele eklenmiştir.
* **Otomatik Ceza Hesaplama:** İade tarihi geçen kitaplar için gün bazlı ceza algoritması arka planda çalışmaktadır.

### 4. Kullanıcı Arayüzü (Frontend)
* **Teknolojiler:** HTML5, CSS3 ve JavaScript (Fetch API) kullanılmıştır.
* **Tasarım:** Responsive ve modern (Glassmorphism) tasarım dili kullanılmıştır.
* **Modüller:**
    * Giriş ve Kayıt Ekranları
    * Kullanıcı Kütüphane Arayüzü (Arama, Puanlama, Ödünç Alma)
    * Yönetim Paneli (Admin Dashboard, İstatistikler, Kullanıcı Yönetimi)

### 5. Dokümantasyon
* **Swagger UI:** Tüm API uç noktaları "/swagger-ui/index.html" adresinde test edilebilir şekilde dökümante edilmiştir.

## Kullanılan Teknolojiler

* **Dil:** Java 17
* **Framework:** Spring Boot 3.x
* **Veritabanı:** MySQL
* **Güvenlik:** Spring Security, JWT
* **Araçlar:** Maven, VS Code, Postman

## Kurulum ve Çalıştırma

1.  Projeyi klonlayın veya indirin.
2.  MySQL veritabanında "KutuphaneDB" isminde bir veritabanı oluşturun.
3.  "application.properties" dosyasındaki veritabanı ve mail bilgilerini güncelleyin.
4.  Projeyi Maven ile derleyin (mvn clean install).
5.  Uygulamayı çalıştırın.
6.  Tarayıcıdan "http://localhost:8080" adresine gidin.

---
**Geliştirici:** Berat Berker KAYA
**Ders:** Veritabanı Yönetim Sistemleri
**Dönem:** 2025-2026 Güz Dönemi