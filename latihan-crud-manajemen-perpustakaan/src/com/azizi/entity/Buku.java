package com.azizi.entity;

public class Buku {
    private int id;
    private String judul;
    private String pengarang;
    private String isbn;
    private Integer tahunTerbit;
    private Integer jumlahStok;

    public Buku(int id, String judul, String pengarang, String isbn, Integer tahunTerbit, Integer jumlahStok) {
        this.id = id;
        this.judul = judul;
        this.pengarang = pengarang;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.jumlahStok = jumlahStok;
    }

    public Buku(String judul, String pengarang, String isbn, Integer tahunTerbit, Integer jumlahStok) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.jumlahStok = jumlahStok;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPengarang() {
        return pengarang;
    }

    public void setPengarang(String pengarang) {
        this.pengarang = pengarang;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getTahunTerbit() {
        return tahunTerbit;
    }

    public void setTahunTerbit(Integer tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }

    public Integer getJumlahStok() {
        return jumlahStok;
    }

    public void setJumlahStok(Integer jumlahStok) {
        this.jumlahStok = jumlahStok;
    }

    @Override
    public String toString() {
        return "Buku{" +
                "id=" + id +
                ", judul='" + judul + '\'' +
                ", pengarang='" + pengarang + '\'' +
                ", isbn='" + isbn + '\'' +
                ", tahunTerbit=" + tahunTerbit +
                ", jumlahStok=" + jumlahStok +
                '}';
    }
}
