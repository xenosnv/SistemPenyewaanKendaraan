package sistempenyewaankendaraan.factory;

import sistempenyewaankendaraan.strategy.SewaStrategy;
import sistempenyewaankendaraan.strategy.SewaHarian;
import sistempenyewaankendaraan.strategy.SewaMingguan;
import sistempenyewaankendaraan.strategy.SewaBulanan;

public class SewaFactory {

    public static SewaStrategy create(String jenis) {
        switch (jenis.toLowerCase()) {
            case "harian":   return new SewaHarian();
            case "mingguan": return new SewaMingguan();
            case "bulanan":  return new SewaBulanan();
            default: throw new IllegalArgumentException("Jenis sewa tidak dikenal: " + jenis);
        }
    }
}
