/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Asus
 */
public class Petugas extends User {
      public Petugas(int idUser, String nama, String username, String password) {
        super(idUser, nama, username, password);
    }

    @Override
    public void tampilkanMenu() {
        System.out.println("=== MENU PETUGAS ===");
        System.out.println("1. Proses Peminjaman");
        System.out.println("2. Proses Pengembalian");
    }

    public void prosesPeminjaman() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void prosesPengembalian() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
