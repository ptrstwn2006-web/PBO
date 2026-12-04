package Pert08;

import java.util.Scanner;

public class Person {
    protected String nama;
    protected int umur;

    public Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public void perkenalan() {
        System.out.println("Halo, nama saya " + nama + ", umur " + umur + " tahun.");
    }
}

class Student extends Person {
    private final String nim;

    public Student(String nama, int umur, String nim) {
        super(nama, umur);
        this.nim = nim;
    }

    public void infoMahasiswa() {
        perkenalan();
        System.out.println("NIM: " + nim);
    }
}

class Instructor extends Person {
    private final String mataKuliah;

    public Instructor(String nama, int umur, String mataKuliah) {
        super(nama, umur);
        this.mataKuliah = mataKuliah;
    }

    public void infoDosen() {
        perkenalan();
        System.out.println("Mengampu: " + mataKuliah);
    }
}

class MainPerson {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== DATA MAHASISWA ===");

        System.out.print("Masukkan Nama: ");
        String namaMhs = input.nextLine();

        System.out.print("Masukkan Umur: ");
        int umurMhs = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        Student mhs = new Student(namaMhs, umurMhs, nim);

        System.out.println("\n=== DATA DOSEN ===");

        System.out.print("Masukkan Nama: ");
        String namaDosen = input.nextLine();

        System.out.print("Masukkan Umur: ");
        int umurDosen = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan Mata Kuliah: ");
        String mataKuliah = input.nextLine();

        Instructor dsn = new Instructor(namaDosen, umurDosen, mataKuliah);

        System.out.println("\n=== INFORMASI ===");

        mhs.infoMahasiswa();

        System.out.println("---");

        dsn.infoDosen();

        input.close();
    }
}