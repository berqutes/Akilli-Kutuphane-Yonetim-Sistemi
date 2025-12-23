package com.kutuphane.yonetim.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kutuphane.yonetim.entity.Puan;
import com.kutuphane.yonetim.repository.KitapRepository;
import com.kutuphane.yonetim.repository.KullaniciRepository;
import com.kutuphane.yonetim.repository.PuanRepository;

@Service
public class PuanService {

    @Autowired
    private PuanRepository puanRepository;
    @Autowired
    private KullaniciRepository kullaniciRepository;
    @Autowired
    private KitapRepository kitapRepository;

    // PUAN VERME METODU
    public String puanVer(Long kullaniciId, Long kitapId, int puan) {
        if (puan < 1 || puan > 5) return "Puan 1 ile 5 arasında olmalı!";

        Optional<Puan> eskiPuan = puanRepository.findByKullaniciIdAndKitapId(kullaniciId, kitapId);

        Puan yeniPuan;
        if (eskiPuan.isPresent()) {
            yeniPuan = eskiPuan.get(); // Zaten vermişse güncelle
        } else {
            yeniPuan = new Puan(); // Yoksa yeni oluştur
            yeniPuan.setKullanici(kullaniciRepository.findById(kullaniciId).orElseThrow());
            yeniPuan.setKitap(kitapRepository.findById(kitapId).orElseThrow());
        }
        
        yeniPuan.setPuanDegeri(puan);
        puanRepository.save(yeniPuan);
        return "Puan kaydedildi: " + puan;
    }

    // ORTALAMA HESAPLAMA
    public double ortalamaGetir(Long kitapId) {
        List<Puan> puanlar = puanRepository.findByKitapId(kitapId);
        if (puanlar.isEmpty()) return 0.0;

        double toplam = 0;
        for (Puan p : puanlar) {
            toplam += p.getPuanDegeri();
        }
        return toplam / puanlar.size();
    }
}