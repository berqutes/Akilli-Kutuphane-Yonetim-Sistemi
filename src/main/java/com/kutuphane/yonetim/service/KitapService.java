package com.kutuphane.yonetim.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kutuphane.yonetim.entity.Kategori;
import com.kutuphane.yonetim.entity.Kitap;
import com.kutuphane.yonetim.entity.Yazar;
import com.kutuphane.yonetim.repository.KategoriRepository;
import com.kutuphane.yonetim.repository.KitapRepository;
import com.kutuphane.yonetim.repository.YazarRepository;

@Service
public class KitapService {

    @Autowired
    private KitapRepository kitapRepository;
    
    @Autowired
    private YazarRepository yazarRepository;
    
    @Autowired
    private KategoriRepository kategoriRepository;

    // Tüm Kitapları Getir
    public List<Kitap> tumKitaplariGetir() {
        return kitapRepository.findAll();
    }

    // Basit Kayıt
    public Kitap kitapKaydet(Kitap kitap) {
        return kitapRepository.save(kitap);
    }

    public List<Kitap> kitapAra(String kelime) {
        // Artık repository'deki özel sorguyu çağırıyoruz
        return kitapRepository.aramaYap(kelime);
    }

    // Detaylı Kitap Ekleme (Yazar ve Kategori Kontrollü)
    public Kitap kitapEkleIsimle(String kitapAdi, int sayfa, int stok, String yazarAdi, String kategoriAdi) {
        // 1. Yazarı bul, yoksa YARAT
        Yazar yazar = yazarRepository.findByAdSoyad(yazarAdi)
                .orElseGet(() -> {
                    Yazar yeniYazar = new Yazar();
                    yeniYazar.setAdSoyad(yazarAdi);
                    return yazarRepository.save(yeniYazar);
                });

        // 2. Kategoriyi bul, yoksa YARAT
        Kategori kategori = kategoriRepository.findByKategoriTuru(kategoriAdi)
                .orElseGet(() -> {
                    Kategori yeniKat = new Kategori();
                    yeniKat.setKategoriTuru(kategoriAdi);
                    return kategoriRepository.save(yeniKat);
                });

        // 3. Kitabı Oluştur ve Kaydet
        Kitap kitap = new Kitap();
        kitap.setKitapAdi(kitapAdi);
        kitap.setSayfaSayisi(sayfa);
        kitap.setStokAdedi(stok);
        kitap.setYazar(yazar);
        kitap.setKategori(kategori);

        return kitapRepository.save(kitap);
    }
}