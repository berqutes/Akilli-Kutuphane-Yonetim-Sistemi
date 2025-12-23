package com.kutuphane.yonetim.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kutuphane.yonetim.entity.Kullanici;

public interface KullaniciRepository extends JpaRepository<Kullanici, Long> {
    
    Kullanici findByEmail(String email);

    // !!! YENİ ARAMA SORGUSU !!!
    // Ad Soyad içinde arama yapar (Büyük küçük harf fark etmez)
    List<Kullanici> findByAdSoyadContainingIgnoreCase(String adSoyad);
}