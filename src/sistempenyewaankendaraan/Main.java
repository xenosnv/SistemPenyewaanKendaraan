package sistempenyewaankendaraan;

import sistempenyewaankendaraan.factory.SewaFactory;
import sistempenyewaankendaraan.model.Kendaraan;
import sistempenyewaankendaraan.service.PenyewaanService;
import sistempenyewaankendaraan.strategy.SewaStrategy;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEM PENYEWAAN KENDARAAN ===");
        System.out.print("Nama Kendaraan (contoh: Honda Beat): ");
        String nama = sc.nextLine();

        System.out.print("Jenis Kendaraan (Motor/Mobil/Truk): ");
        String jenis = sc.nextLine();

        System.out.print("Harga per Hari (Rp): ");
        double harga = sc.nextDouble();

        System.out.print("Jenis Sewa (harian/mingguan/bulanan): ");
        String jenisSewa = sc.next();

        System.out.print("Durasi: ");
        int durasi = sc.nextInt();

        // Factory buat strategy
        SewaStrategy strategy = SewaFactory.create(jenisSewa);

        // Buat object kendaraan dan set strategy
        Kendaraan kendaraan = new Kendaraan(nama, jenis, harga);
        kendaraan.setStrategy(strategy);

        // Proses dan tampilkan hasil
        PenyewaanService service = new PenyewaanService();
        service.prosesSewa(kendaraan, durasi);
    }
}