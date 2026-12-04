package Pert10;

public class HewanBerenang extends Hewan {
    private String organBerenang;

    public HewanBerenang(String namaHewan, String habitat, String organBerenang) {
        super(namaHewan, habitat);
        this.organBerenang = organBerenang;
    }

    public String getOrganBerenang() {
        return organBerenang;
    }

    public void setOrganBerenang(String organBerenang) {
        this.organBerenang = organBerenang;
    }

    @Override
    protected void bergerak() {
        System.out.println(namaHewan + " bergerak dengan berenang di air menggunakan " + organBerenang + ".");
    }
}