package Pert07;

public class TypicalCallingSequence {

    public static void main(String[] args) {
        System.out.println("1. Proses pembelian tiket dimulai");
        prosesTiket(); 
        System.out.println("4. Proses pembelian tiket selesai");
    }

    static void prosesTiket() { 
        System.out.println("2. Tiket sedang diproses");
        cetakTiket(); 
        System.out.println("3. Tiket berhasil diproses");
    }
    
    static void cetakTiket() { 
        System.out.println("Tiket sedang dicetak");
    }
}