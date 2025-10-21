package com.Praktikum.data;

public class Book {
    private String namaBuku;
    private String idBook;
    private String namaPenulis;
    private int stokBuku;

    public Book(String namaBuku, String idBook, String namaPenulis, int stokBuku) {
        this.namaBuku = namaBuku;
        this.idBook = idBook;
        this.namaPenulis = namaPenulis;
        this.stokBuku = stokBuku;
    }

    public String getNamaBuku() {
        return namaBuku;
    }

    public String getIdBook() {
        return idBook;
    }

    public String getNamaPenulis() {
        return namaPenulis;
    }

    public int getStokBuku() {
        return stokBuku;
    }
}