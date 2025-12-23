package com.kutuphane.yonetim.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kutuphane.yonetim.entity.Kitap;
import com.kutuphane.yonetim.entity.Kullanici;
import com.kutuphane.yonetim.entity.Odunc;
import com.kutuphane.yonetim.repository.KitapRepository;
import com.kutuphane.yonetim.repository.KullaniciRepository;
import com.kutuphane.yonetim.repository.OduncRepository;

@Service
public class OduncService {

    @Autowired
    private OduncRepository oduncRepository;

    @Autowired
    private KitapRepository kitapRepository;

    @Autowired
    private KullaniciRepository kullaniciRepository;

    @Autowired
    private EmailService emailService; // <-- POSTACIYI ÇAĞIRDIK

    // 1. KİTAP ÖDÜNÇ VER
    public String kitapOduncVer(Long kullaniciId, Long kitapId) {
        Kullanici kullanici = kullaniciRepository.findById(kullaniciId).orElse(null);
        Kitap kitap = kitapRepository.findById(kitapId).orElse(null);

        if (kullanici != null && kitap != null) {
            if (kitap.getStokAdedi() > 0) {
                // Stoğu düş
                kitap.setStokAdedi(kitap.getStokAdedi() - 1);
                kitapRepository.save(kitap);

                // Kaydı oluştur
                Odunc odunc = new Odunc();
                odunc.setKullanici(kullanici);
                odunc.setKitap(kitap);
                odunc.setAlisTarihi(LocalDate.now());
                
                oduncRepository.save(odunc);
                return "BAŞARILI: Kitap ödünç alındı.";
            } else {
                return "HATA: Stokta kitap kalmadı!";
            }
        }
        return "HATA: Kullanıcı veya Kitap bulunamadı!";
    }

    // 2. KİTAP İADE AL (CEZA HESAPLAMALI VE MAİL GÖNDERMELİ)
    public String kitapIadeAl(Long oduncId) {
        Odunc odunc = oduncRepository.findById(oduncId).orElse(null);

        if (odunc != null) {
            if (odunc.getTeslimTarihi() != null) {
                return "Bu kitap zaten iade edilmiş!";
            }

            // 1. İade Tarihini İşle (Bugün olarak ayarla)
            LocalDate bugun = LocalDate.now();
            odunc.setTeslimTarihi(bugun);
            oduncRepository.save(odunc);

            // 2. Stoğu Artır (Kitap rafa döndü)
            Kitap kitap = odunc.getKitap();
            kitap.setStokAdedi(kitap.getStokAdedi() + 1);
            kitapRepository.save(kitap);

            // 3. CEZA KONTROLÜ VE MAİL GÖNDERİMİ
            long izinVerilenGun = 14;
            long gunlukCeza = 150; // Günlük 150 TL Ceza
            
            // Alış tarihi ile bugün arasındaki farkı hesapla
            long gecenGun = ChronoUnit.DAYS.between(odunc.getAlisTarihi(), bugun);
            
            // Eğer süre sınırını geçtiyse
            if (gecenGun > izinVerilenGun) {
                long gecikilenGun = gecenGun - izinVerilenGun;
                double cezaTutari = gecikilenGun * gunlukCeza;

                // Maili Arka Planda Gönder (Site donmasın diye Thread açıyoruz)
                new Thread(() -> {
                    emailService.cezaBildirimMaili(
                        odunc.getKullanici().getEmail(),
                        odunc.getKullanici().getAdSoyad(),
                        kitap.getKitapAdi(),
                        gecikilenGun,
                        cezaTutari
                    );
                }).start();
                
                return "İADE ALINDI. (DİKKAT: " + (long)cezaTutari + " TL Gecikme Cezası Kesildi ve Kullanıcıya Mail Atıldı!)";
            }

            return "İADE BAŞARILI: Zamanında teslim için teşekkürler.";
        }
        return "HATA: Kayıt bulunamadı.";
    }

    // 3. DETAYLI GEÇMİŞ (Admin Paneli İçin)
    public List<Map<String, Object>> kullaniciGecmisiDetayli(Long kullaniciId) {
        List<Odunc> kayitlar = oduncRepository.findByKullaniciId(kullaniciId);
        List<Map<String, Object>> gecmisListesi = new ArrayList<>();
        
        for (Odunc o : kayitlar) {
            Map<String, Object> satir = new HashMap<>();
            satir.put("oduncId", o.getId());
            satir.put("kitapAdi", o.getKitap().getKitapAdi());
            satir.put("alisTarihi", o.getAlisTarihi());
            satir.put("teslimTarihi", o.getTeslimTarihi());
            
            if (o.getTeslimTarihi() == null) {
                satir.put("durum", "Okuyor");
                satir.put("iadeEdildiMi", false);
            } else {
                satir.put("durum", "İade Etti");
                satir.put("iadeEdildiMi", true);
            }
            gecmisListesi.add(satir);
        }
        return gecmisListesi;
    }

    // 4. CEZALAR LİSTESİ (Sadece gecikenleri getirir)
    public List<Map<String, Object>> gecikmisleriGetir() {
        List<Odunc> hepsi = oduncRepository.findAll();
        List<Map<String, Object>> cezaListesi = new ArrayList<>();
        
        long gunlukCeza = 150; 
        long izinVerilenGun = 14; 
        LocalDate bugun = LocalDate.now();

        for (Odunc odunc : hepsi) {
            // Sadece iade edilmemiş (teslim tarihi null) kitaplara bakıyoruz
            if (odunc.getTeslimTarihi() == null) {
                long gecenGun = ChronoUnit.DAYS.between(odunc.getAlisTarihi(), bugun);
                
                if (gecenGun > izinVerilenGun) {
                    long gecikilenGun = gecenGun - izinVerilenGun;
                    long toplamCeza = gecikilenGun * gunlukCeza;

                    Map<String, Object> satir = new HashMap<>();
                    satir.put("kullaniciAdi", odunc.getKullanici().getAdSoyad());
                    satir.put("kitapAdi", odunc.getKitap().getKitapAdi());
                    satir.put("alinanTarih", odunc.getAlisTarihi());
                    satir.put("gecenGun", gecenGun);
                    satir.put("gecikmeSuresi", gecikilenGun);
                    satir.put("cezaTutari", toplamCeza);
                    cezaListesi.add(satir);
                }
            }
        }
        return cezaListesi;
    }
}