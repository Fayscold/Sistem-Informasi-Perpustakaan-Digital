/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

/**
 *
 * @author Asus
 */
public class DendaHarianStrategy implements StrategiDenda {
     private double tarifPerHari;

    public DendaHarianStrategy(double tarifPerHari) {
        if (tarifPerHari < 0) {
            throw new IllegalArgumentException("Tarif denda tidak valid.");
        }

        this.tarifPerHari = tarifPerHari;
    }

    @Override
    public double hitungDenda(int hariTerlambat) {
        if (hariTerlambat < 0) {
            throw new IllegalArgumentException(
                    "Hari keterlambatan tidak boleh negatif.");
        }

        return hariTerlambat * tarifPerHari;
    }
}
