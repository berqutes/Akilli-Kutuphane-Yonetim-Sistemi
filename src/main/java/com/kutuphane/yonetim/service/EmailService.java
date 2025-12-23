package com.kutuphane.yonetim.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void hosgeldinMailiGonder(String kime, String isim) {
        try {
            SimpleMailMessage mesaj = new SimpleMailMessage();
            mesaj.setFrom("SENIN_MAIL_ADRESIN@gmail.com"); // Kendi mailini yaz
            mesaj.setTo(kime);
            mesaj.setSubject("Aramıza Hoş Geldin! 📚");
            mesaj.setText("Merhaba " + isim + ",\n\n" +
                    "Kütüphane Yönetim Sistemine kaydın başarıyla oluşturuldu.\n" +
                    "Artık dilediğin kitabı inceleyebilir, puan verebilirsin.\n\n" +
                    "Keyifli Okumalar!\n" +
                    "Kütüphane Yönetimi");

            mailSender.send(mesaj);
            System.out.println("✅ MAIL GÖNDERİLDİ: " + kime);
        } catch (Exception e) {
            System.out.println("❌ MAIL HATASI: " + e.getMessage());
        }
    }


    public void cezaBildirimMaili(String kime, String isim, String kitapAdi, long gecikmeGun, double cezaTutari) {
        try {
            SimpleMailMessage mesaj = new SimpleMailMessage();
            mesaj.setFrom("SENIN_GERCEK_MAILIN@gmail.com"); // Burası application.properties ile aynı olsun
            mesaj.setTo(kime);
            mesaj.setSubject("⚠️ Gecikme Cezası Bildirimi");
            
            mesaj.setText("Sayın " + isim + ",\n\n" +
                    "Kütüphanemizden aldığınız '" + kitapAdi + "' isimli kitabı " + gecikmeGun + " gün geç iade ettiniz.\n" +
                    "Sisteme yansıyan ceza tutarınız: " + cezaTutari + " TL'dir.\n\n" +
                    "Lütfen en kısa sürede ödeme yapınız.\n" +
                    "Kütüphane Yönetimi");

            mailSender.send(mesaj);
            System.out.println("⚠️ CEZA MAİLİ GÖNDERİLDİ: " + kime);
        } catch (Exception e) {
            System.out.println("❌ MAİL HATASI: " + e.getMessage());
        }
    }
}