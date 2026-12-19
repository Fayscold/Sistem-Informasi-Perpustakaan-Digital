/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Asus
 */
public class Buku {
    private int idBuku;
    private String judul;
    private String penulis;
    private String penerbit;
    private int tahunTerbit;
    private boolean tersedia;

    public Buku(int idBuku, String judul, String penulis,
                String penerbit, int tahunTerbit, boolean tersedia) {
        if (idBuku <= 0 || judul == null || judul.isBlank()
                || penulis == null || penulis.isBlank()
                || penerbit == null || penerbit.isBlank()
                || tahunTerbit <= 0) {
            throw new IllegalArgumentException("Data buku tidak valid.");
        }

        this.idBuku = idBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.penerbit = penerbit;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = tersedia;
    }

    public boolean cekKetersediaan() {
        return tersedia;
    }

    public void ubahStatus(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public String getJudul() {
        return judul;
    }
}
