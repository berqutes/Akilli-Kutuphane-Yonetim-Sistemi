package com.kutuphane.yonetim.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kutuphane.yonetim.service.OduncService;

@RestController
@RequestMapping("/api/odunc")
public class OduncController {

    @Autowired
    private OduncService oduncService;

    // Kitap Al
    @PostMapping("/al")
    public String kitapAl(@RequestParam Long kullaniciId, @RequestParam Long kitapId) {
        return oduncService.kitapOduncVer(kullaniciId, kitapId);
    }

    // YENİ: Kitap İade Et
    @PostMapping("/iade")
    public String kitapIade(@RequestParam Long oduncId) {
        return oduncService.kitapIadeAl(oduncId);
    }

    // YENİ: Kullanıcı Geçmişi (Detaylı)
    @GetMapping("/kullanici-gecmisi")
    public List<Map<String, Object>> kullaniciGecmisi(@RequestParam Long kullaniciId) {
        return oduncService.kullaniciGecmisiDetayli(kullaniciId);
    }

    // Cezalar
    @GetMapping("/cezalar")
    public List<Map<String, Object>> cezalariListele() {
        return oduncService.gecikmisleriGetir();
    }
}