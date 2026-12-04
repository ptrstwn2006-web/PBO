package Pert08;
public class Mahasiswa {
    private final String nim;
    private final String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public Mahasiswa (String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS){
        this.nim = nim;
        this.nama = nama;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }
    public String getNim(){
        return nim;
    }
    public String getNama(){
        return nama;
    }
    public double nilaiTugas(){
        return nilaiTugas;
    }
    public double nilaiUTS(){
        return nilaiUTS;
    }
    public double nilaiUAS(){
        return nilaiUAS;
    }

    public void setnilaiTugas (double nilaiTugas){
        if(nilaiTugas >= 0 & nilaiTugas <= 100){
            this.nilaiTugas = nilaiTugas;
        }else{
            System.out.println("Nilai Tidak Valid");
        }
    }

    public void setNilaiUTS (double nilaiUTS){
        if(nilaiUTS >= 0 & nilaiUTS <= 100){
            this.nilaiUTS = nilaiUTS;
        }else{
            System.out.println("Nilai Tidak Valid");
        }
    }

    public void setNilaiUAS (double nilaiUAS){
        if(nilaiUAS >= 0 & nilaiUAS <= 100){
            this.nilaiUAS = nilaiUAS;
        }else{
            System.out.println("Nilai Tidak Valid");
        }
    }

    public String tentukanStatus(){
        double ratarata = (nilaiTugas + nilaiUTS + nilaiUAS) / 3;
        if(ratarata >= 60 && ratarata <= 100){
            return "LULUS";
        }else{
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Mahasiswa mahasiswa1 = new Mahasiswa("12345", "John Doe", 80, 75, 90);
        System.out.println("NIM: " + mahasiswa1.getNim()); 
    }
}