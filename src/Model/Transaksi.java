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
public  abstract class Transaksi {
    private int idTransaksi;
    private LocalDate tanggalTransaksi;

    public Transaksi(int idTransaksi, LocalDate tanggalTransaksi) {
        if (idTransaksi <= 0 || tanggalTransaksi == null) {
            throw new IllegalArgumentException("Data transaksi tidak valid.");
        }

        this.idTransaksi = idTransaksi;
        this.tanggalTransaksi = tanggalTransaksi;
    }

    public abstract String getJenisTransaksi();
}

