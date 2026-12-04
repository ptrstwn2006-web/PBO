package Pert10;

public class HewanTerbang extends Hewan {
    private double bentangSayap;

    public HewanTerbang(String namaHewan, String habitat, double bentangSayap) {
        super(namaHewan, habitat);
        this.bentangSayap = bentangSayap;
    }

    public double getBentangSayap() {
        return bentangSayap;
    }

    public void setBentangSayap(double bentangSayap) {
        this.bentangSayap = bentangSayap;
    }

    @Override
    protected void bergerak() {
        System.out.println(namaHewan + " bergerak dengan terbang di udara dengan bentang sayap " + bentangSayap + " meter.");
    }
}