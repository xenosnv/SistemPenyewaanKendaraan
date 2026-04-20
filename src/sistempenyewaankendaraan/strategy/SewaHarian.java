package sistempenyewaankendaraan.strategy;

public class SewaHarian implements SewaStrategy {

    @Override
    public double hitungBiaya(int durasi, double hargaPerHari) {
        return durasi * hargaPerHari;
    }

    @Override
    public String getDeskripsi() {
        return "Sewa Harian (x hari)";
    }
}
