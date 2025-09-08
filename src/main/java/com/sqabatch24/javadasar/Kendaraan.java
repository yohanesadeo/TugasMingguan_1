package com.sqabatch24.javadasar;

public class Kendaraan {
    private String mesin;
    private byte jumlahRoda;
    private String noRangka;
    private String nopol;
    private String merek;
    private int harga;

    // setter method
    public void setNopol(String nomorPolisi) {
        nopol = nomorPolisi;
    }

    public void setMerek (String merekKendaraan) {
        merek = merekKendaraan;
    }

    public void setHarga (int hargaKendaraan) {
        harga = hargaKendaraan;
    }

    // getter method
    public String getNopol() {
        return nopol;
    }

    public String getMerek() {
        return merek;
    }

    public int getHarga() {
        return harga;
    }
}
