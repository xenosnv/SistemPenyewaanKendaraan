package sistempenyewaankendaraan.model;

import sistempenyewaankendaraan.strategy.SewaStrategy;

public class Kendaraan {
    private String nama;
    private String jenis;
    private double hargaPerHari;
    private SewaStrategy strategy;

    public Kendaraan(String nama, String jenis, double hargaPerHari) {
        this.nama = nama;
        this.jenis = jenis;
        this.hargaPerHari = hargaPerHari;
    }

    public void setStrategy(SewaStrategy strategy) {
        this.strategy = strategy;
    }

    public double hitungBiaya(int durasi) {
        return strategy.hitungBiaya(durasi, hargaPerHari);
    }

    public String getNama() { return nama; }
    public String getJenis() { return jenis; }
    public double getHargaPerHari() { return hargaPerHari; }
    public SewaStrategy getStrategy() { return strategy; }
}
