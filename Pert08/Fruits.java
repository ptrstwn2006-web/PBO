package Pert08;

import java.util.Scanner;

public class Fruits {
    protected String nama;
    protected String warna;

    public Fruits(String nama, String warna) {
        this.nama = nama;
        this.warna = warna;
    }

    public void tampilkanInfo() {
        System.out.println("Buah: " + nama);
        System.out.println("Warna: " + warna);
    }
}

class Durian extends Fruits {
    private String variasi;

    public Durian(String nama, String warna, String variasi) {
        super(nama, warna);
        this.variasi = variasi;
    }

    public void infoDurian() {
        tampilkanInfo();
        System.out.println("Variasi: " + variasi);
    }
}

class Mango extends Fruits {
    private boolean siapMakan;

    public Mango(String nama, String warna, boolean siapMakan) {
        super(nama, warna);
        this.siapMakan = siapMakan;
    }

    public void infoMango() {
        tampilkanInfo();
        System.out.println("Siap Makan: " + (siapMakan ? "Ya" : "Belum"));
    }
}

class MainFruits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA DURIAN ===");

        System.out.print("Nama Buah: ");
        String namaDurian = input.nextLine();

        System.out.print("Warna: ");
        String warnaDurian = input.nextLine();

        System.out.print("Variasi: ");
        String variasi = input.nextLine();

        Durian durian = new Durian(namaDurian, warnaDurian, variasi);

        System.out.println("\n=== INPUT DATA MANGGA ===");

        System.out.print("Nama Buah: ");
        String namaMangga = input.nextLine();

        System.out.print("Warna: ");
        String warnaMangga = input.nextLine();

        System.out.print("Siap Makan (true/false): ");
        boolean siapMakan = input.nextBoolean();

        Mango mangga = new Mango(namaMangga, warnaMangga, siapMakan);

        System.out.println("\n=== INFORMASI BUAH ===");

        durian.infoDurian();

        System.out.println("---");

        mangga.infoMango();

        input.close();
    }
}