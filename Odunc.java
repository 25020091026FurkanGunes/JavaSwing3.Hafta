/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kutuphane;


import java.time.LocalDate;

public class Odunc {

    private Ogrenci ogrenci;
    private Kitap kitap;
    private LocalDate alisTarihi;
    private LocalDate teslimTarihi;
    private String durum;

    // Kurucu metot
    public Odunc(Ogrenci ogrenci, Kitap kitap) {
        this.ogrenci = ogrenci;
        this.kitap = kitap;
        this.alisTarihi = LocalDate.now();
        this.teslimTarihi = alisTarihi.plusDays(30);
        this.durum = "Ödünçte";
    }

    public Ogrenci getOgrenci() {
        return ogrenci;
    }

    public void setOgrenci(Ogrenci ogrenci) {
        this.ogrenci = ogrenci;
    }

    public Kitap getKitap() {
        return kitap;
    }

    public void setKitap(Kitap kitap) {
        this.kitap = kitap;
    }

    public LocalDate getAlisTarihi() {
        return alisTarihi;
    }

    public void setAlisTarihi(LocalDate alisTarihi) {
        this.alisTarihi = alisTarihi;
    }

    public LocalDate getTeslimTarihi() {
        return teslimTarihi;
    }

    public void setTeslimTarihi(LocalDate teslimTarihi) {
        this.teslimTarihi = teslimTarihi;
    }

    public String getDurum() {
        return durum;
    }

    public void setDurum(String durum) {
        this.durum = durum;
    }
}

