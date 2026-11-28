package Pert5 {

import java.util.Scanner;

public class Pertemuan5 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Tiket tiket = new Tiket();

        System.out.println("TIKET KOLAM RENANG");
        System.out.println("1. Anak-anak - Rp20000");
        System.out.println("2. Dewasa    - Rp30000");
        System.out.println("3. Pelajar   - Rp25000");

        System.out.print("Pilih jenis tiket (1-3): ");
        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                tiket.jenis = "Anak-anak";
                tiket.harga = 20000;
                break;
            case 2:
                tiket.jenis = "Dewasa";
                tiket.harga = 30000;
                break;
            case 3:
                tiket.jenis = "Pelajar";
                tiket.harga = 25000;
                break;
            default:
                tiket.jenis = "Tidak tersedia";
                tiket.harga = 0;
                break;
        }

        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = input.nextInt();

        int total = tiket.harga * jumlah;

        System.out.print("Masukkan diskon (%): ");
        double diskon = input.nextDouble();

        double potongan = total * diskon / 100;
        double totalBayar = total - potongan;

        System.out.println("\nDETAIL PEMESANAN");
        System.out.println("Jenis Tiket : " + tiket.jenis);
        System.out.println("Harga       : Rp" + tiket.harga);
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Total       : Rp" + total);
        System.out.println("Diskon      : " + diskon + "%");
        System.out.println("Potongan    : Rp" + potongan);
        System.out.println("Total Bayar : Rp" + totalBayar);

        if (jumlah > 0 && tiket.harga > 0 && diskon >= 0 && diskon <= 100) {
            System.out.println("Pesanan valid");
        } else {
            System.out.println("Pesanan tidak valid");
        }

        int hasil = hitungTotal(tiket.harga, jumlah);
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
}

class Tiket {
    String jenis;
    int harga;
}
}