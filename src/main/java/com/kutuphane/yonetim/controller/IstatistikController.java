package com.kutuphane.yonetim.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kutuphane.yonetim.repository.KitapRepository;
import com.kutuphane.yonetim.repository.KullaniciRepository;
import com.kutuphane.yonetim.service.OduncService;

@RestController
@RequestMapping("/api/istatistik")
public class IstatistikController {

    @Autowired
    private KitapRepository kitapRepository;

    @Autowired
    private KullaniciRepository kullaniciRepository;

    @Autowired
    private OduncService oduncService;

    @GetMapping("/genel")
    public Map<String, Object> getIstatistikler() {
        Map<String, Object> veri = new HashMap<>();

        // 1. Toplam Kitap Sayısı
        long toplamKitap = kitapRepository.count();

        // 2. Toplam Kullanıcı Sayısı
        long toplamKullanici = kullaniciRepository.count();

        // 3. Ceza ve Gecikme Bilgileri (Service'den çekiyoruz)
        List<Map<String, Object>> cezalar = oduncService.gecikmisleriGetir();
        long gecikmisKitapSayisi = cezalar.size();
        
        // 4. Toplam Ceza Tutarı
        double toplamCeza = 0;
        for (Map<String, Object> c : cezalar) {
            // Matematik: Object -> Long -> Double çevrimi
            Object tutarObj = c.get("cezaTutari");
            if (tutarObj instanceof Long) {
                toplamCeza += (Long) tutarObj;
            } else if (tutarObj instanceof Double) {
                toplamCeza += (Double) tutarObj;
            }
        }

        veri.put("toplamKitap", toplamKitap);
        veri.put("toplamKullanici", toplamKullanici);
        veri.put("gecikmisKitap", gecikmisKitapSayisi);
        veri.put("toplamCeza", toplamCeza);

        return veri;
    }
}