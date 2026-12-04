package Pert10;

public class Hewan {
    protected String namaHewan;
    private String habitat;

    public Hewan(String namaHewan, String habitat) {
        this.namaHewan = namaHewan;
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    protected void bergerak() {
        System.out.println(namaHewan + " sedang bergerak.");
    }

    public void tampilkanData() {
        System.out.println("Nama Hewan : " + namaHewan);
        System.out.println("Habitat    : " + getHabitat());
        bergerak();
    }
}