    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    package com.pbo.uts1;

    /**
     *
     * @author win11pro
     */
    public class Main {

        public static void main(String[] args) {
            String line = "=".repeat(55);

            // 1. User 
            System.out.println(line);
            System.out.println("  DEMO: User");
            System.out.println(line);

            User user = new User("U001", "budi@email.com", "rahasia123");

            System.out.print("[index]   "); user.index();
            System.out.print("[store]   "); user.store();

            user.setEmail("budi.updated@email.com");
            System.out.print("[update]  "); user.update();
            System.out.print("[destroy] "); user.destroy();

            // 2. Penerbit
            System.out.println(line);
            System.out.println("  DEMO: Penerbit");
            System.out.println(line);

            Penerbit penerbit = new Penerbit("P001", "Gramedia", "Jakarta");

            System.out.print("[index]   "); penerbit.index();
            System.out.print("[store]   "); penerbit.store();

            penerbit.setAlamatPenerbit("Bandung");
            System.out.print("[update]  "); penerbit.update();
            System.out.print("[destroy] "); penerbit.destroy();

            // 3. Buku (menggunakan objek Penerbit di atas)
            System.out.println(line);
            System.out.println("  DEMO: Buku");
            System.out.println(line);

            Buku buku = new Buku("B001", "Laskar Pelangi", "Andrea Hirata", "2005", penerbit);

            System.out.print("[index]   "); buku.index();
            System.out.print("[store]   "); buku.store();

            buku.setTahun("2006");
            System.out.print("[update]  "); buku.update();
            System.out.print("[destroy] "); buku.destroy();

            System.out.println(line);
        }
    }
