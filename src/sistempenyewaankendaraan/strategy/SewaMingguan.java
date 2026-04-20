package sistempenyewaankendaraan.strategy;

public class SewaMingguan implements SewaStrategy {

    @Override
    public double hitungBiaya(int durasi, double hargaPerHari) {
        // Diskon 10% untuk sewa mingguan
        return durasi * 7 * hargaPerHari * 0.90;
    }

    @Override
    public String getDeskripsi() {
        return "Sewa Mingguan (diskon 10%)";
    }
}
