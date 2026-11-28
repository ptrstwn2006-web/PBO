package ProjectAkhir; //Menentukan bahwa class TiketDewasa berada di dalam package ProjectAkhir.

public class TiketDewasa extends Tiket { //Membuat class TiketDewasa yang mewarisi atribut dan method dari class induk, yaitu Tiket.

    public TiketDewasa() {  //Merupakan constructor yang dijalankan ketika objek TiketDewasa dibuat.
        super("Dewasa", 30000); //Memanggil constructor class induk (Tiket) dengan mengirimkan dua nilai,
    }
}

//Kesimpulan: Class TiketDewasa menggunakan inheritance agar dapat menggunakan atribut dan method dari class Tiket tanpa harus membuat ulang.