/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Asus
 */
public class Admin extends User {
        public Admin(int idUser, String nama, String username, String password) {
        super(idUser, nama, username, password);
    }

    @Override
    public void tampilkanMenu() {
        System.out.println("=== MENU ADMIN ===");
        System.out.println("1. Kelola Data Buku");
        System.out.println("2. Kelola Data Anggota");
        System.out.println("3. Kelola Data Petugas");
    }

    public void kelolaDataBuku() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void kelolaDataAnggota() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void kelolaDataPetugas() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
