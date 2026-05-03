/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.uts1;

/**
 *
 * @author win11pro
 */
public class User {

    private String id;
    private String email;
    private String password;

    private static final String TABLE = "user";

    public User(String id, String email, String password) {
        this.id       = id;
        this.email    = email;
        this.password = password;
    }

    // Getters
    public String getId()       { return id; }
    public String getEmail()    { return email; }
    public String getPassword() { return password; }

    // Setters
    public void setId(String id)             { this.id = id; }
    public void setEmail(String email)       { this.email = email; }
    public void setPassword(String password) { this.password = password; }

    // operasi CRUD metode laravel resource kontrol

    public void index() {
        System.out.println("SELECT * FROM " + TABLE + ";");
    }

    public void create() {
        System.out.println("Membuka form tambah User...");
    }

    public void store() {
        System.out.println(
            "INSERT INTO " + TABLE + " (id, email, password) VALUES ('" +
            id + "', '" + email + "', '" + password + "');"
        );
    }

    public void edit() {
        System.out.println("Membuka form edit User (id=" + id + ")...");
    }

    public void update() {
        System.out.println(
            "UPDATE " + TABLE + " SET email='" + email +
            "', password='" + password +
            "' WHERE id='" + id + "';"
        );
    }

    public void destroy() {
        System.out.println("DELETE FROM " + TABLE + " WHERE id='" + id + "';");
    }
}
