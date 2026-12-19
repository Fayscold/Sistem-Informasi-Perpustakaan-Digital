/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author Asus
 */
public class Peminjaman extends Transaksi {
       private LocalDate tanggalPinjam;
    private LocalDate tanggalJatuhTempo;

    private Anggota peminjam;
    private Buku buku;

    public Peminjaman(int idTransaksi, LocalDate tanggalPinjam,
                      LocalDate tanggalJatuhTempo,
                      Anggota peminjam, Buku buku) {

        super(idTransaksi, tanggalPinjam);

        if (tanggalJatuhTempo == null
                || tanggalJatuhTempo.isBefore(tanggalPinjam)
                || peminjam == null || buku == null) {
            throw new IllegalArgumentException("Data peminjaman tidak valid.");
        }

        this.tanggalPinjam = tanggalPinjam;
        this.tanggalJatuhTempo = tanggalJatuhTempo;
        this.peminjam = peminjam;
        this.buku = buku;
    }

    @Override
    public String getJenisTransaksi() {
        return "Peminjaman";
    }

    public int hitungKeterlambatan() {
        LocalDate hariIni = LocalDate.now();

        if (hariIni.isAfter(tanggalJatuhTempo)) {
            return (int) ChronoUnit.DAYS.between(
                    tanggalJatuhTempo, hariIni);
        }

        return 0;
    }

    public Buku getBuku() {
        return buku;
    }
}
