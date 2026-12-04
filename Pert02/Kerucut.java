package Pert02;

import java.util.Scanner;

public class Kerucut {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("===Kerucut===");
        System.out.print("Masukkan jari-jari =");
        double jarijari = input.nextDouble();
        System.out.print("Masukkan tinggi = ");
        double tinggi = input.nextDouble();

        double volumekerucut = (Math.PI * Math.pow (jarijari,2)* tinggi)/3;

        System.out.println("Hasil volume kerucut = " + volumekerucut);

        input.close();
    }
}