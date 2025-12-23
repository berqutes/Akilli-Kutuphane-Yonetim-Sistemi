package com.kutuphane.yonetim.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Kitaplar")
public class Kitap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kitap_adi")
    private String kitapAdi;

    @Column(name = "sayfa_sayisi")
    private int sayfaSayisi;

    @Column(name = "stok_adedi")
    private int stokAdedi;

    // --- YENİ BAĞLANTILAR (Eskiden yazarId idi, şimdi Nesne oldu) ---
    
    @ManyToOne
    @JoinColumn(name = "yazar_id") // Veritabanındaki sütun adı
    private Yazar yazar;

    @ManyToOne
    @JoinColumn(name = "kategori_id") // Veritabanındaki sütun adı
    private Kategori kategori;

    // --- GETTER VE SETTER METOTLARI ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getKitapAdi() { return kitapAdi; }
    public void setKitapAdi(String kitapAdi) { this.kitapAdi = kitapAdi; }

    public int getSayfaSayisi() { return sayfaSayisi; }
    public void setSayfaSayisi(int sayfaSayisi) { this.sayfaSayisi = sayfaSayisi; }

    public int getStokAdedi() { return stokAdedi; }
    public void setStokAdedi(int stokAdedi) { this.stokAdedi = stokAdedi; }

    // İşte hata veren o meşhur metotlar artık burada:
    public Yazar getYazar() { return yazar; }
    public void setYazar(Yazar yazar) { this.yazar = yazar; }

    public Kategori getKategori() { return kategori; }
    public void setKategori(Kategori kategori) { this.kategori = kategori; }
}