package com.kutuphane.yonetim.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kutuphane.yonetim.entity.Puan;

public interface PuanRepository extends JpaRepository<Puan, Long> {
    // Bir kitabın tüm puanlarını getir (Ortalama hesaplamak için)
    List<Puan> findByKitapId(Long kitapId);

    // Bir kullanıcı bu kitaba daha önce puan vermiş mi? (Kontrol için)
    Optional<Puan> findByKullaniciIdAndKitapId(Long kullaniciId, Long kitapId);
}