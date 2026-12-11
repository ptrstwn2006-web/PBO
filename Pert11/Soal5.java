import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan pertama (a): ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan kedua (b): ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException | ArithmeticException e) {
                if (e instanceof InputMismatchException) {
                    System.out.println("Input harus berupa angka!");
                    sc.next();
                } else {
                    System.out.println("Bilangan kedua tidak boleh 0!");
                }
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
