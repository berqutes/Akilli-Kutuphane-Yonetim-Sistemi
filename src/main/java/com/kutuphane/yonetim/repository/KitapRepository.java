package com.kutuphane.yonetim.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kutuphane.yonetim.entity.Kitap;

public interface KitapRepository extends JpaRepository<Kitap, Long> {
    
    // Kategoriye göre bul
    List<Kitap> findByKategoriId(Long kategoriId);

    // !!! GARANTİ SORGULAMA !!!
    // Hem kitap adına bak, hem yazar adına bak. Yazar yoksa bile hata verme (LEFT JOIN).
    @Query("SELECT k FROM Kitap k LEFT JOIN k.yazar y WHERE " +
           "LOWER(k.kitapAdi) LIKE LOWER(CONCAT('%', :kelime, '%')) OR " +
           "(y.adSoyad IS NOT NULL AND LOWER(y.adSoyad) LIKE LOWER(CONCAT('%', :kelime, '%')))")
    List<Kitap> aramaYap(@Param("kelime") String kelime);
}