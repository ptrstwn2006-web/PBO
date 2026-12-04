package Pert10;

public class HewanBerjalan extends Hewan {
    private int jumlahKaki;

    public HewanBerjalan(String namaHewan, String habitat, int jumlahKaki) {
        super(namaHewan, habitat);
        this.jumlahKaki = jumlahKaki;
    }

    public int getJumlahKaki() {
        return jumlahKaki;
    }

    public void setJumlahKaki(int jumlahKaki) {
        this.jumlahKaki = jumlahKaki;
    }

    @Override
    protected void bergerak() {
        System.out.println(namaHewan + " bergerak dengan berjalan menggunakan " + jumlahKaki + " kaki.");
    }
}