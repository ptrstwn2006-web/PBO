package Pert08;

import java.util.Scanner;

class EmployeeData {
    protected String nama;
    protected String nim;

    public EmployeeData(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
    }
}

class Prodi extends EmployeeData {
    protected String prodi;

    public Prodi(String nama, String nim, String prodi) {
        super(nama, nim);
        this.prodi = prodi;
    }

    public void tampilkanProdi() {
        tampilkanData();
        System.out.println("Prodi: " + prodi);
    }
}

class Fakultas extends Prodi {
    private final String fakultas;

    public Fakultas(String nama, String nim, String prodi, String fakultas) {
        super(nama, nim, prodi);
        this.fakultas = fakultas;
    }

    public void tampilkanFakultas() {
        tampilkanProdi();
        System.out.println("Fakultas: " + fakultas);
    }
}

public class Employee {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        System.out.print("Masukkan Prodi: ");
        String prodi = input.nextLine();

        System.out.print("Masukkan Fakultas: ");
        String fakultas = input.nextLine();

        Fakultas mahasiswa = new Fakultas(nama, nim, prodi, fakultas);

        System.out.println("\n=== DATA MAHASISWA ===");
        mahasiswa.tampilkanFakultas();
        }
    }
}