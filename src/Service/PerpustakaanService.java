/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import Model.Anggota;
import Model.Buku;
import Model.Peminjaman;
import Model.Pengembalian;
import Exception.BukuTidakTersediaException;
import Exception.TransaksiTidakDitemukanException;
/**
 *
 * @author Asus
 */
public class PerpustakaanService implements DapatDicari {
     private StrategiDenda strategiDenda;
    private List<Buku> daftarBuku;

    public PerpustakaanService(List<Buku> daftarBuku) {
        if (daftarBuku == null) {
            throw new IllegalArgumentException(
                    "Daftar buku tidak boleh null.");
        }

        this.daftarBuku = new ArrayList<>(daftarBuku);
    }

    public void setStrategiDenda(StrategiDenda strategi) {
        if (strategi == null) {
            throw new IllegalArgumentException(
                    "Strategi denda tidak boleh null.");
        }

        this.strategiDenda = strategi;
    }

    @Override
    public Buku cariBuku(String kataKunci) {
        if (kataKunci == null || kataKunci.isBlank()) {
            throw new IllegalArgumentException(
                    "Kata kunci pencarian tidak boleh kosong.");
        }

        for (Buku buku : daftarBuku) {
            if (buku.getJudul().toLowerCase()
                    .contains(kataKunci.toLowerCase())) {
                return buku;
            }
        }

        return null;
    }

    public Peminjaman prosesPeminjaman(
            Anggota anggota, Buku buku)
            throws BukuTidakTersediaException {

        if (anggota == null || buku == null) {
            throw new IllegalArgumentException(
                    "Anggota dan buku harus tersedia.");
        }

        if (!buku.cekKetersediaan()) {
            throw new BukuTidakTersediaException(
                    "Buku sedang tidak tersedia.");
        }

        LocalDate tanggalPinjam = LocalDate.now();
        LocalDate tanggalJatuhTempo = tanggalPinjam.plusDays(7);

        int idTransaksi = (int) (System.nanoTime() & 0x7fffffff);

        Peminjaman peminjaman = new Peminjaman(
                idTransaksi,
                tanggalPinjam,
                tanggalJatuhTempo,
                anggota,
                buku
        );

        buku.ubahStatus(false);

        return peminjaman;
    }

    public Pengembalian prosesPengembalian(
            Peminjaman peminjaman)
            throws TransaksiTidakDitemukanException {

        if (peminjaman == null) {
            throw new TransaksiTidakDitemukanException(
                    "Data peminjaman tidak ditemukan.");
        }

        int hariTerlambat = peminjaman.hitungKeterlambatan();

        double jumlahDenda = 0;

        if (hariTerlambat > 0) {
            if (strategiDenda == null) {
                throw new IllegalStateException(
                        "Strategi denda belum ditentukan.");
            }

            jumlahDenda = strategiDenda.hitungDenda(hariTerlambat);
        }

        int idTransaksi = (int) (System.nanoTime() & 0x7fffffff);

        Pengembalian pengembalian = new Pengembalian(
                idTransaksi,
                LocalDate.now(),
                jumlahDenda,
                peminjaman
        );

        peminjaman.getBuku().ubahStatus(true);

        return pengembalian;
    }
}
