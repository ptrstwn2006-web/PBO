package ProjectAkhir;
import java.util.Scanner;

public class PengelolaanTiketKolamRenang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Tiket[] tiket = {
            new TiketAnak(),
            new TiketDewasa(),
            new TiketPelajar()
        };

        int[] jumlah = new int[3];
        int total = 0;
        int totalTiket = 0;

        System.out.println("===== TIKET KOLAM RENANG =====");
        System.out.println("1. Anak-anak - Rp20000");
        System.out.println("2. Dewasa    - Rp30000");
        System.out.println("3. Pelajar   - Rp25000");

        for (int i = 0; i < 3; i++) {
            System.out.print("Jumlah tiket " + tiket[i].getJenis() + ": ");
            jumlah[i] = input.nextInt();

            if (jumlah[i] < 0) {
                System.out.println("Jumlah tiket tidak boleh negatif.");
                input.close();
                return;
            }
        }

        System.out.println("\n===== MENU DISKON =====");
        System.out.println("1. Menggunakan Diskon");
        System.out.println("2. Tidak Menggunakan Diskon");
        System.out.print("Pilih menu: ");
        int pilihan = input.nextInt();

        double diskon = 0;

        if (pilihan == 1) {
            System.out.print("Masukkan diskon (0-10%): ");
            diskon = input.nextDouble();

            if (diskon < 0 || diskon > 10) {
                System.out.println("Diskon hanya boleh 0-10%.");
                input.close();
                return;
            }

        } else if (pilihan == 2) {
            System.out.println("Tidak menggunakan diskon.");
        } else {
            System.out.println("Pilihan tidak tersedia.");
            input.close();
            return;
        }

        System.out.println("\n===== DETAIL PEMESANAN =====");

        for (int i = 0; i < 3; i++) {
            if (jumlah[i] > 0) {
                int subtotal = tiket[i].getHarga() * jumlah[i];
                total += subtotal;
                totalTiket += jumlah[i];

                System.out.println("\nJenis Tiket : " + tiket[i].getJenis());
                System.out.println("Harga       : Rp" + tiket[i].getHarga());
                System.out.println("Jumlah      : " + jumlah[i]);
                System.out.println("Subtotal    : Rp" + subtotal);
            }
        }

        double potongan = total * diskon / 100;
        double totalBayar = total - potongan;

        System.out.println("\nTotal Tiket : " + totalTiket);
        System.out.println("Total       : Rp" + total);
        System.out.println("Diskon      : " + diskon + "%");
        System.out.println("Potongan    : Rp" + potongan);
        System.out.println("Total Bayar : Rp" + totalBayar);

        if (totalTiket > 0) {
            System.out.println("Pesanan valid");
        } else {
            System.out.println("Pesanan tidak valid");
        }

        input.close();
    }
}