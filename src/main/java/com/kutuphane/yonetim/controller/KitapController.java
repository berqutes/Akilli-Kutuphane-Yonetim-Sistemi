package com.kutuphane.yonetim.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kutuphane.yonetim.entity.Kitap;
import com.kutuphane.yonetim.service.KitapService;

@RestController
@RequestMapping("/api/kitap")
public class KitapController {

    @Autowired
    private KitapService kitapService;

    // 1. LİSTELEME
    @GetMapping("/listele")
    public List<Kitap> listele() {
        return kitapService.tumKitaplariGetir();
    }

    // 2. ARAMA YAPMA (BU ÇOK ÖNEMLİ!)
    @GetMapping("/ara")
    public List<Kitap> ara(@RequestParam String sorgu) {
        return kitapService.kitapAra(sorgu);
    }

    // 3. BASİT EKLEME
    @PostMapping("/ekle")
    public Kitap ekle(@RequestBody Kitap kitap) {
        return kitapService.kitapKaydet(kitap);
    }

    // 4. DETAYLI EKLEME
    @PostMapping("/ekle-detayli")
    public Kitap ekleDetayli(@RequestBody KitapEklemeIstegi istek) {
        return kitapService.kitapEkleIsimle(
            istek.kitapAdi, 
            istek.sayfaSayisi, 
            istek.stokAdedi, 
            istek.yazarAdi, 
            istek.kategoriAdi
        );
    }

    public static class KitapEklemeIstegi {
        public String kitapAdi;
        public int sayfaSayisi;
        public int stokAdedi;
        public String yazarAdi;
        public String kategoriAdi;
    }
}