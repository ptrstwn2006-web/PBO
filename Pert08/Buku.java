package Pert08;

public class Buku {
    String judul;
    String Penulis;
    String tahunTerbit;

    public Buku (String judul, String Penulis, String tahun){
        this.judul = judul;
        this.Penulis = Penulis;
        this.tahunTerbit = tahun;
    }

    public void tampilkaninfo(){
        System.out.println("===Pilih Buku===");
        System.out.println("Judul   :" + judul);
        System.out.println("Penulis :" + Penulis);
        System.out.println("Tahun   :" + tahunTerbit);
    }

    public static void main(String[] args) {
        Buku buku1 = new Buku("Kisah anak pertama", "Putra", "2023");
        Buku buku2 = new Buku("Dewasa yang bijak", "Putri", "2025");
        Buku buku3 = new Buku("Takdirku", "Putro", "2023");
        buku1.tampilkaninfo();
        buku2.tampilkaninfo();
        buku3.tampilkaninfo();
    }
}