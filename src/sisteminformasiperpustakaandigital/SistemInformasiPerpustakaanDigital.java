/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sisteminformasiperpustakaandigital;
import java.util.ArrayList;
import java.util.List;

import Model.Anggota;
import Model.Buku;
import Model.Peminjaman;
import Model.Pengembalian;

import Service.PerpustakaanService;
import Service.DendaHarianStrategy;

import Exception.BukuTidakTersediaException;
import Exception.TransaksiTidakDitemukanException;
/**
 *
 * @author Asus
 */
public class SistemInformasiPerpustakaanDigital {
    public static void main(String[] args) {
            
        Buku buku1 = new Buku(
                1,
                "Pemrograman Java",
                "Budi Santoso",
                "Informatika",
                2024,
                true
        );

        Buku buku2 = new Buku(
                2,
                "Dasar Pemrograman",
                "Andi Wijaya",
                "Media Ilmu",
                2023,
                true
        );

      
        List<Buku> daftarBuku = new ArrayList<>();
        daftarBuku.add(buku1);
        daftarBuku.add(buku2);

      
        Anggota anggota = new Anggota(
                1,
                "Nabiela",
                "nabiela",
                "12345",
                "Kudus",
                "08123456789"
        );

     
        PerpustakaanService service =
                new PerpustakaanService(daftarBuku);

      
        service.setStrategiDenda(
                new DendaHarianStrategy(1000)
        );

     
        System.out.println("=== SISTEM INFORMASI PERPUSTAKAAN ===");

        if (anggota.login("Faisal", "12345")) {
            System.out.println("Login berhasil.");
        }

      
        System.out.println("\n=== PENCARIAN BUKU ===");

        Buku hasil = service.cariBuku("Java");

        if (hasil != null) {
            System.out.println("Buku ditemukan.");
            System.out.println("Judul: " + hasil.getJudul());
        } else {
            System.out.println("Buku tidak ditemukan.");
        }

      
        System.out.println("\n=== PROSES PEMINJAMAN ===");

        try {
            Peminjaman peminjaman =
                    service.prosesPeminjaman(anggota, buku1);

            System.out.println("Peminjaman berhasil.");
            System.out.println("Jenis: "
                    + peminjaman.getJenisTransaksi());

            // Contoh pengembalian
            System.out.println("\n=== PROSES PENGEMBALIAN ===");

            Pengembalian pengembalian =
                    service.prosesPengembalian(peminjaman);

            System.out.println("Pengembalian berhasil.");
            System.out.println("Jenis: "
                    + pengembalian.getJenisTransaksi());
            System.out.println("Denda: Rp"
                    + pengembalian.hitungDenda());

        } catch (BukuTidakTersediaException
                | TransaksiTidakDitemukanException e) {

            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }

        System.out.println("\nProgram selesai.");
    }
    
}
    

