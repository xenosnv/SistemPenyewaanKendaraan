package sistempenyewaankendaraan.strategy;

public interface SewaStrategy {
    double hitungBiaya(int durasi, double hargaPerHari);
    String getDeskripsi();
}
