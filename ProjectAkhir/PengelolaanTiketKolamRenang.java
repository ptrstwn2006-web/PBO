package ProjectAkhir;
import java.util.Scanner;

public class PengelolaanTiketKolamRenang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Tiket tiket = new Tiket("", 0);

        System.out.println("TIKET KOLAM RENANG");
        System.out.println("1. Anak-anak - Rp20000");
        System.out.println("2. Dewasa    - Rp30000");
        System.out.println("3. Pelajar   - Rp25000");
        System.out.print("Pilih jenis tiket (1-3): ");
        int pilihan = input.nextInt();

        switch (pilihan) {
            // INHERITANCE: Menggunakan class turunan TiketAnak
            case 1:
                tiket = new TiketAnak();
                break;

            // INHERITANCE: Menggunakan class turunan TiketDewasa
            case 2:
                tiket = new TiketDewasa();
                break;

            // INHERITANCE: Menggunakan class turunan TiketPelajar
            case 3:
                tiket = new TiketPelajar();
                break;

            default:
                tiket.setJenis("Tidak tersedia");
                tiket.setHarga(0);
                break;
        }

        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = input.nextInt();

        System.out.print("Masukkan diskon (%): ");
        double diskon = input.nextDouble();

        System.out.println("\nDETAIL PEMESANAN");
        tampilkanDetailPemesanan(tiket, jumlah, diskon);

        System.out.println("\n=== DATA TIKET ===");
        Tiket dataTiket = tiket;
        tampilkanDataTiket(dataTiket);

        input.close();
    }

    static void tampilkanTiket(String jenis, int harga) {
        System.out.println("Jenis Tiket : " + jenis);
        System.out.println("Harga       : Rp" + harga);
    }

    static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    static void tampilkanDetailPemesanan(Tiket tiket, int jumlah, double diskon) {
        int total = hitungTotal(tiket.getHarga(), jumlah);
        double potongan = total * diskon / 100;
        double totalBayar = total - potongan;

        tampilkanTiket(tiket.getJenis(), tiket.getHarga());

        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Total       : Rp" + total);
        System.out.println("Diskon      : " + diskon + "%");
        System.out.println("Potongan    : Rp" + potongan);
        System.out.println("Total Bayar : Rp" + totalBayar);

        if (jumlah > 0 && tiket.getHarga() > 0
        && diskon >= 0 && diskon <= 100) {
        System.out.println("Pesanan valid");
        } else {
        System.out.println("Pesanan tidak valid");
        }
    }

    static int hitungLaporanTotal(int harga, int jumlah) {
        int total = harga * jumlah;
        return total;
    }

    static void tampilkanDataTiket(Tiket data) {
        System.out.println("Jenis Tiket : " + data.getJenis());
        System.out.println("Harga Tiket : Rp" + data.getHarga());
    }
}