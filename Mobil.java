package com.rental.model;

public class Mobil {
    private String nama;
    private String tipe;
    private int harga;

    // Constructor
    public Mobil(String nama, String tipe, int harga) {
        this.nama = nama;
        this.tipe = tipe;
        this.harga = harga;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getTipe() {
        return tipe;
    }

    public int getHarga() {
        return harga;
    }

    // Method tampilkan info
    public void tampilkanInfo() {
        System.out.println("Mobil: " + nama);
        System.out.println("Tipe : " + tipe);
        System.out.println("Harga: Rp " + harga + " / hari");
        System.out.println("--------------------------");
    }
}