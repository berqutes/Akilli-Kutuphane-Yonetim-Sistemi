package com.kutuphane.yonetim.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kutuphane.yonetim.entity.Kullanici;
import com.kutuphane.yonetim.repository.KullaniciRepository;

@Service
public class KullaniciService {

    @Autowired
    private KullaniciRepository kullaniciRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService; // <-- POSTACIYI ÇAĞIRDIK

    public List<Kullanici> tumKullanicilariGetir() {
        return kullaniciRepository.findAll();
    }
    
    public List<Kullanici> kullaniciAra(String isim) {
        return kullaniciRepository.findByAdSoyadContainingIgnoreCase(isim);
    }

    public Kullanici kullaniciKaydet(Kullanici kullanici) {
        String sifreliSifre = passwordEncoder.encode(kullanici.getSifre());
        kullanici.setSifre(sifreliSifre);
        
        if (kullanici.getRol() == null || kullanici.getRol().isEmpty()) {
            kullanici.setRol("USER");
        }
        
        Kullanici kaydedilen = kullaniciRepository.save(kullanici);

        // !!! İŞTE BURADA MAİL ATIYORUZ !!!
        // Kayıt başarılıysa mail gönder (Arka planda çalışır, sistemi yavaşlatmaz)
        new Thread(() -> {
            emailService.hosgeldinMailiGonder(kaydedilen.getEmail(), kaydedilen.getAdSoyad());
        }).start();

        return kaydedilen;
    }
    
    public void durumDegistir(Long id, boolean durum) {
        Kullanici k = kullaniciRepository.findById(id).orElse(null);
        if (k != null) {
            k.setAktif(durum);
            kullaniciRepository.save(k);
        }
    }
}