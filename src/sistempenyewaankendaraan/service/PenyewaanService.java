package sistempenyewaankendaraan.service;

import sistempenyewaankendaraan.model.Kendaraan;

public class PenyewaanService {

    public void prosesSewa(Kendaraan kendaraan, int durasi) {
        double total = kendaraan.hitungBiaya(durasi);

        System.out.println("\n===== STRUK PENYEWAAN =====");
        System.out.println("Kendaraan  : " + kendaraan.getNama());
        System.out.println("Jenis      : " + kendaraan.getJenis());
        System.out.println("Jenis Sewa : " + kendaraan.getStrategy().getDeskripsi());
        System.out.println("Durasi     : " + durasi);
        System.out.printf( "Harga/Hari : Rp %.0f%n", kendaraan.getHargaPerHari());
        System.out.printf( "Total      : Rp %.0f%n", total);
        System.out.println("===========================\n");
    }
}
