package sistempenyewaankendaraan.strategy;

public class SewaBulanan implements SewaStrategy {

    @Override
    public double hitungBiaya(int durasi, double hargaPerHari) {
        // Diskon 20% untuk sewa bulanan
        return durasi * 30 * hargaPerHari * 0.80;
    }

    @Override
    public String getDeskripsi() {
        return "Sewa Bulanan (diskon 20%)";
    }
}
