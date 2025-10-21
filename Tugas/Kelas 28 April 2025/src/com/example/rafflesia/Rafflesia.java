package com.example.rafflesia;

public class Rafflesia {
    public int ukuranBunga;
    public int umur;

    public Rafflesia(int ukuranBunga, int umur){
        this.ukuranBunga = ukuranBunga;
        this.umur = umur;
    }

    public void tumbuh(){
        System.out.println("Bunga Rafflesia, Ukuran: " + ukuranBunga + " usia bunga: " + umur);
    }
}
