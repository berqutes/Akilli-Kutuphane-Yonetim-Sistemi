package com.kutuphane.yonetim.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.kutuphane.yonetim.entity.Kategori;
import java.util.Optional;

public interface KategoriRepository extends JpaRepository<Kategori, Long> {
    // Türüne göre kategori bulma yeteneği ekliyoruz
    Optional<Kategori> findByKategoriTuru(String kategoriTuru);
}