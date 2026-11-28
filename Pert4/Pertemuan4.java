package Pert4 {

public class Pertemuan4 {

    public static void main(String[] args) {

        Tiket tiket = new Tiket();

        tiket.jenis = "Dewasa";
        tiket.harga = 30000;

        int jumlah = 2;
        int total = tiket.harga * jumlah;

        System.out.println("Jenis Tiket : " + tiket.jenis);
        System.out.println("Harga       : Rp" + tiket.harga);
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Total       : Rp" + total);

        if (jumlah > 0) {
            System.out.println("Pesanan valid");
        } else {
            System.out.println("Pesanan tidak valid");
        }

        int hasil = hitungTotal(tiket.harga, jumlah);
        System.out.println("Hasil Hitung: Rp" + hasil);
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