/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Asus
 */
public class Anggota  extends User  {
      private String alamat;
    private String noTelepon;

    public Anggota(int idUser, String nama, String username,
                   String password, String alamat, String noTelepon) {
        super(idUser, nama, username, password);

        if (alamat == null || alamat.isBlank()
                || noTelepon == null || noTelepon.isBlank()) {
            throw new IllegalArgumentException("Data anggota tidak valid.");
        }

        this.alamat = alamat;
        this.noTelepon = noTelepon;
    }

    @Override
    public void tampilkanMenu() {
        System.out.println("=== MENU ANGGOTA ===");
        System.out.println("1. Cari Buku");
        System.out.println("2. Lihat Riwayat Peminjaman");
    }

    public void lihatRiwayatPeminjaman() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
