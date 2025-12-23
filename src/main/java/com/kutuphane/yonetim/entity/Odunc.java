package com.kutuphane.yonetim.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Odunc")
public class Odunc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "odunc_id")
    private Long id;

    // KULLANICI BAĞLANTISI
    @ManyToOne
    @JoinColumn(name = "kullanici_id")
    private Kullanici kullanici;

    // KİTAP BAĞLANTISI
    @ManyToOne
    @JoinColumn(name = "kitap_id")
    private Kitap kitap;

    @Column(name = "alis_tarihi")
    private LocalDate alisTarihi;

    @Column(name = "teslim_tarihi")
    private LocalDate teslimTarihi;

    // --- GETTER VE SETTER METOTLARI (İşte eksik olanlar bunlar!) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Kullanici getKullanici() { return kullanici; }
    public void setKullanici(Kullanici kullanici) { this.kullanici = kullanici; }

    public Kitap getKitap() { return kitap; }
    public void setKitap(Kitap kitap) { this.kitap = kitap; }

    public LocalDate getAlisTarihi() { return alisTarihi; }
    public void setAlisTarihi(LocalDate alisTarihi) { this.alisTarihi = alisTarihi; }

    public LocalDate getTeslimTarihi() { return teslimTarihi; }
    public void setTeslimTarihi(LocalDate teslimTarihi) { this.teslimTarihi = teslimTarihi; }
}