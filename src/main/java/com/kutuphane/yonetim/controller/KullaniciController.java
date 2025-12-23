package com.kutuphane.yonetim.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kutuphane.yonetim.entity.Kullanici;
import com.kutuphane.yonetim.repository.KullaniciRepository;
import com.kutuphane.yonetim.service.KullaniciService;
import com.kutuphane.yonetim.util.JwtUtil;

@RestController
@RequestMapping("/api/kullanici")
public class KullaniciController {

    @Autowired
    private KullaniciService kullaniciService;

    @Autowired
    private KullaniciRepository kullaniciRepository;

    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    // ... (Diğer Kayıt ve Giriş metotların burada aynı kalacak) ...

    @PostMapping("/kayit")
    public Kullanici kayit(@RequestBody Kullanici kullanici) {
        return kullaniciService.kullaniciKaydet(kullanici);
    }

    @PostMapping("/giris")
    public Map<String, Object> giris(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String sifre = body.get("sifre");
        Kullanici kullanici = kullaniciRepository.findByEmail(email);
        Map<String, Object> response = new HashMap<>();

        if (kullanici != null) {
            if (passwordEncoder.matches(sifre, kullanici.getSifre())) {
                if (!kullanici.isAktif()) throw new RuntimeException("Hesabınız yasaklanmıştır!");
                String token = jwtUtil.generateToken(kullanici.getEmail());
                response.put("token", token);
                response.put("id", kullanici.getId());
                response.put("adSoyad", kullanici.getAdSoyad());
                response.put("email", kullanici.getEmail());
                response.put("rol", kullanici.getRol());
                return response;
            }
        }
        throw new RuntimeException("Hatalı E-posta veya Şifre!");
    }

    @GetMapping("/listele")
    public List<Kullanici> listele() {
        return kullaniciService.tumKullanicilariGetir();
    }

    // !!! YENİ ARAMA KAPISI !!!
    @GetMapping("/ara")
    public List<Kullanici> ara(@RequestParam String isim) {
        return kullaniciService.kullaniciAra(isim);
    }
    
    @PostMapping("/durum-degistir")
    public void durumDegistir(@RequestParam Long id, @RequestParam boolean aktif) {
        kullaniciService.durumDegistir(id, aktif);
    }
}