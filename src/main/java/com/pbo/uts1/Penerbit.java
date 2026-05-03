/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.uts1;

/**
 *
 * @author win11pro
 */
public class Penerbit {

    private String id;
    private String namaPenerbit;
    private String alamatPenerbit;

    private static final String TABLE = "penerbit";

    public Penerbit(String id, String namaPenerbit, String alamatPenerbit) {
        this.id             = id;
        this.namaPenerbit   = namaPenerbit;
        this.alamatPenerbit = alamatPenerbit;
    }

    // Getters
    public String getId()              { return id; }
    public String getNamaPenerbit()    { return namaPenerbit; }
    public String getAlamatPenerbit()  { return alamatPenerbit; }

    // Setters
    public void setId(String id)                      { this.id = id; }
    public void setNamaPenerbit(String namaPenerbit)  { this.namaPenerbit = namaPenerbit; }
    public void setAlamatPenerbit(String alamat)      { this.alamatPenerbit = alamat; }

    // operasi CRUD metode laravel resource kontrol

    public void index() {
        System.out.println("SELECT * FROM " + TABLE + ";");
    }

    public void create() {
        System.out.println("Membuka form tambah Penerbit...");
    }

    public void store() {
        System.out.println(
            "INSERT INTO " + TABLE + " (id, nama_penerbit, alamat_penerbit) VALUES ('" +
            id + "', '" + namaPenerbit + "', '" + alamatPenerbit + "');"
        );
    }

    public void edit() {
        System.out.println("Membuka form edit Penerbit (id=" + id + ")...");
    }

    public void update() {
        System.out.println(
            "UPDATE " + TABLE + " SET nama_penerbit='" + namaPenerbit +
            "', alamat_penerbit='" + alamatPenerbit +
            "' WHERE id='" + id + "';"
        );
    }

    public void destroy() {
        System.out.println("DELETE FROM " + TABLE + " WHERE id='" + id + "';");
    }
}
