package Pert07;

public class CallFramesReferenceVariable {
    public static void main(String[] args) {
        int hargaAwal = 15000;
        int hargaBaru = hargaAwal;

        System.out.println("Harga baru sebelum perubahan: " + hargaBaru);
        hargaBaru = 20000;

        System.out.println("Harga awal: " + hargaAwal);
        System.out.println("Harga baru: " + hargaBaru);
        System.out.println();

        TiketData data1 = new TiketData("Dewasa");
        TiketData data2 = data1; 

        data2.jenis = "Pelajar/Mahasiswaw";

        System.out.println("Jenis tiket melalui data1: " + data1.jenis);
        System.out.println("Jenis tiket melalui data2: " + data2.jenis);
    }
}

class TiketData {
    String jenis;
    TiketData(String jenis) {
        this.jenis = jenis;
    }
}