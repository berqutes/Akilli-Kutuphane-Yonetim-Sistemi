package com.kutuphane.yonetim.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.kutuphane.yonetim.entity.Yazar;
import java.util.Optional;

public interface YazarRepository extends JpaRepository<Yazar, Long> {
    // İsimle yazar bulma yeteneği ekliyoruz
    Optional<Yazar> findByAdSoyad(String adSoyad);
}