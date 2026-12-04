package Pert07;

public class CallFramesSimpleVariables {

    public static void main(String[] args) {
        int jumlahTiket = 20;
        System.out.println("Jumlah tiket yang tersedia: " + jumlahTiket);
        cekTiket();
        System.out.println("Jumlah tiket setelah pengecekan: " + jumlahTiket);
    }

    static void cekTiket() {
        int stokTiket = 30;
        System.out.println("Jumlah stok tiket yang diperiksa: " + stokTiket);
    }
}