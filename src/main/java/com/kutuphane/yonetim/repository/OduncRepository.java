package com.kutuphane.yonetim.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kutuphane.yonetim.entity.Odunc; // <-- İŞTE EKSİK OLAN BU SATIRDI!

public interface OduncRepository extends JpaRepository<Odunc, Long> {
    // Kullanıcının aldığı tüm kitapları getir
    List<Odunc> findByKullaniciId(Long kullaniciId);
}