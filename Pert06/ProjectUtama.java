package Pert06;
import java.util.Scanner;

public class ProjectUtama {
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
            case 1:
                tiket.setJenis("Anak-anak");
                tiket.setHarga(20000);
                break;
            case 2:
                tiket.setJenis("Dewasa");
                tiket.setHarga(30000);
                break;
            case 3:
                tiket.setJenis("Pelajar");
                tiket.setHarga(25000);
                break;
            default:
                tiket.setJenis("Tidak tersedia");
                tiket.setHarga(0);
                break;
        }

        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = input.nextInt();

        int total = hitungTotal(tiket.getHarga(), jumlah);

        System.out.print("Masukkan diskon (%): ");
        double diskon = input.nextDouble();
        double potongan = total * diskon / 100;
        double totalBayar = total - potongan;

        System.out.println("\nDETAIL PEMESANAN");
        System.out.println("Jenis Tiket : " + tiket.getJenis());
        System.out.println("Harga       : Rp" + tiket.getHarga());
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Total       : Rp" + total);
        System.out.println("Diskon      : " + diskon + "%");
        System.out.println("Potongan    : Rp" + potongan);
        System.out.println("Total Bayar : Rp" + totalBayar);

        if (jumlah > 0 && tiket.getHarga() > 0 && diskon >= 0 && diskon <= 100) {
            System.out.println("Pesanan valid");
        } else {
            System.out.println("Pesanan tidak valid");
        }

        int hasil = hitungTotal(tiket.getHarga(), jumlah);
        System.out.println("Hasil Hitung: Rp" + hasil);

        input.close();
    }

    static void tampilkanTiket(String jenis, int harga) {
        System.out.println("Jenis Tiket: " + jenis);
        System.out.println("Harga: Rp" + harga);
    }

    static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    static class Tiket {
        private String jenis;
        private int harga;

        Tiket(String jenis, int harga) {
            this.jenis = jenis;
            this.harga = harga;
        }

        public String getJenis() {
            return jenis;
        }

        public void setJenis(String jenis) {
            this.jenis = jenis;
        }

        public int getHarga() {
            return harga;
        }

        public void setHarga(int harga) {
            this.harga = harga;
        }
    }
}