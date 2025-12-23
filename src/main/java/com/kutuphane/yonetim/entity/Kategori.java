package com.kutuphane.yonetim.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Kategoriler")
public class Kategori {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "kategori_id") // Veritabanındaki isme uyumlu olsun
    private Long id;

    @Column(name = "kategori_turu")
    private String kategoriTuru;

    // Getter ve Setterlar
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getKategoriTuru() { return kategoriTuru; }
    public void setKategoriTuru(String kategoriTuru) { this.kategoriTuru = kategoriTuru; }
}