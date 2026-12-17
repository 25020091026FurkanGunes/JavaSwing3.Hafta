/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kutuphane;


public class Ogrenci {

    private String ogrenciNo;
    private String ad;
    private String soyad;

    // Kurucu metot
    public Ogrenci(String ogrenciNo, String ad, String soyad) {
        this.ogrenciNo = ogrenciNo;
        this.ad = ad;
        this.soyad = soyad;
    }

    // Öğrenci numarası
    public String getOgrenciNo() {
        return ogrenciNo;
    }

    public void setOgrenciNo(String ogrenciNo) {
        this.ogrenciNo = ogrenciNo;
    }

    // Ad
    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    // Soyad
    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    // Öğrenci bilgilerini gösterme
    @Override
    public String toString() {
        return ogrenciNo + " - " + ad + " " + soyad;
    }
}

