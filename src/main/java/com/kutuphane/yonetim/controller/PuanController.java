package com.kutuphane.yonetim.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kutuphane.yonetim.service.PuanService;

@RestController
@RequestMapping("/api/puan")
public class PuanController {

    @Autowired
    private PuanService puanService;

    @PostMapping("/ver")
    public String puanVer(@RequestParam Long kullaniciId, @RequestParam Long kitapId, @RequestParam int puan) {
        return puanService.puanVer(kullaniciId, kitapId, puan);
    }

    @GetMapping("/ortalama")
    public double ortalama(@RequestParam Long kitapId) {
        return puanService.ortalamaGetir(kitapId);
    }
}