/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.time.LocalDate;
/**
 *
 * @author Asus
 */
public class Pengembalian extends Transaksi  {
    private LocalDate tanggalKembali;
    private double jumlahDenda;
    private Peminjaman transaksi;

    public Pengembalian(int idTransaksi, LocalDate tanggalKembali,
                        double jumlahDenda, Peminjaman transaksi) {

        super(idTransaksi, tanggalKembali);

        if (tanggalKembali == null || jumlahDenda < 0 || transaksi == null) {
            throw new IllegalArgumentException("Data pengembalian tidak valid.");
        }

        this.tanggalKembali = tanggalKembali;
        this.jumlahDenda = jumlahDenda;
        this.transaksi = transaksi;
    }

    @Override
    public String getJenisTransaksi() {
        return "Pengembalian";
    }

    public double hitungDenda() {
        return jumlahDenda;
    }
}
