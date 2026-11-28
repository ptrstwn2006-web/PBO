package ProjectAkhir;

public class Tiket {
    private String jenis;
    private int harga;

    public Tiket(String jenis, int harga) {
        this.jenis = jenis;
        this.harga = harga;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public String getJenis() {
        return jenis;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public int getHarga() {
        return harga;
    }
}