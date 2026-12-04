package Pert10;

import java.util.Scanner;

public class MainHewan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT HEWAN BERJALAN ===");
        System.out.print("Nama Hewan  : ");
        String nama1 = input.nextLine();
        System.out.print("Habitat     : ");
        String habitat1 = input.nextLine();
        System.out.print("Jumlah Kaki : ");
        int jumlahKaki = Integer.parseInt(input.nextLine());

        System.out.println("\n=== INPUT HEWAN BERENANG ===");
        System.out.print("Nama Hewan     : ");
        String nama2 = input.nextLine();
        System.out.print("Habitat        : ");
        String habitat2 = input.nextLine();
        System.out.print("Organ Berenang : ");
        String organ = input.nextLine();

        System.out.println("\n=== INPUT HEWAN TERBANG ===");
        System.out.print("Nama Hewan         : ");
        String nama3 = input.nextLine();
        System.out.print("Habitat            : ");
        String habitat3 = input.nextLine();
        System.out.print("Bentang Sayap (cm) : ");
        double bentangSayap = Double.parseDouble(input.nextLine());

        Hewan[] koleksiHewan = {
            new HewanBerjalan(nama1, habitat1, jumlahKaki),
            new HewanBerenang(nama2, habitat2, organ),
            new HewanTerbang(nama3, habitat3, bentangSayap)
        };

        System.out.println("\n=== DEMO POLYMORPHISM HEWAN ===");
        for (Hewan h : koleksiHewan) {
            h.tampilkanData();
            System.out.println("--------------------------------");
        }

        input.close();
    }
}