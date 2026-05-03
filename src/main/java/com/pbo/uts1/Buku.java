/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.uts1;

/**
 *
 * @author win11pro
 */
public class Buku {

    private String   id;
    private String   judul;
    private String   penulis;
    private String   tahun;
    private Penerbit penerbit;

    private static final String TABLE = "buku";

    public Buku(String id, String judul, String penulis, String tahun, Penerbit penerbit) {
        this.id       = id;
        this.judul    = judul;
        this.penulis  = penulis;
        this.tahun    = tahun;
        this.penerbit = penerbit;
    }

    // Getters
    public String   getId()       { return id; }
    public String   getJudul()    { return judul; }
    public String   getPenulis()  { return penulis; }
    public String   getTahun()    { return tahun; }
    public Penerbit getPenerbit() { return penerbit; }

    // Setters
    public void setId(String id)             { this.id = id; }
    public void setJudul(String judul)       { this.judul = judul; }
    public void setPenulis(String penulis)   { this.penulis = penulis; }
    public void setTahun(String tahun)       { this.tahun = tahun; }
    public void setPenerbit(Penerbit p)      { this.penerbit = p; }

    // operasi CRUD metode laravel resource kontrol

    public void index() {
        System.out.println("SELECT * FROM " + TABLE + ";");
    }

    public void create() {
        System.out.println("Membuka form tambah Buku...");
    }

    public void store() {
        System.out.println(
            "INSERT INTO " + TABLE + " (id, judul, penulis, tahun, penerbit_id) VALUES ('" +
            id + "', '" + judul + "', '" + penulis + "', '" + tahun +
            "', '" + penerbit.getId() + "');"
        );
    }

    public void edit() {
        System.out.println("Membuka form edit Buku (id=" + id + ")...");
    }

    public void update() {
        System.out.println(
            "UPDATE " + TABLE + " SET judul='" + judul +
            "', penulis='" + penulis +
            "', tahun='" + tahun +
            "', penerbit_id='" + penerbit.getId() +
            "' WHERE id='" + id + "';"
        );
    }

    public void destroy() {
        System.out.println("DELETE FROM " + TABLE + " WHERE id='" + id + "';");
    }
}
