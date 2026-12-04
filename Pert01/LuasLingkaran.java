package Pert01;

public class LuasLingkaran {
static int hitungLuas(int r) {
    return (int) (Math.PI * Math.pow(r, 2));
}

static int hitungKeliling(int r) {
    return (int) (2 * Math.PI * r);
}

public static void main(String[] args) {
    int jariJari = 7;
    int luas = hitungLuas(jariJari);
    int keliling = hitungKeliling(jariJari);

    System.out.println("Jari-jari = " + jariJari);
    System.out.println("Luas Lingkaran = " + luas);
    System.out.println("Keliling Lingkaran = " + keliling);
    }
}