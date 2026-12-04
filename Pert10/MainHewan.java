package Pert10;

public class MainHewan {
    public static void main(String[] args) {
        Hewan h1 = new HewanBerjalan("Unta", "Padang Pasir", 4);
        Hewan h2 = new HewanBerenang("Salmon", "Laut", "sirip dan ekor");
        Hewan h3 = new HewanTerbang("Elang", "Hutan", 210);

        Hewan[] koleksiHewan = { h1, h2, h3 };

        System.out.println("=== DEMO POLYMORPHISM HEWAN ===");
        for (Hewan h : koleksiHewan) {
            h.tampilkanData();
            System.out.println("--------------------------------");
        }
    }
}