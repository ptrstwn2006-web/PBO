package ProjectAkhir; //Menentukan bahwa class TiketPelajar berada di dalam package ProjectAkhir.

public class TiketPelajar extends Tiket { //Membuat class TiketPelajar yang mewarisi atribut dan method dari class induk, yaitu Tiket.

    public TiketPelajar() { //Merupakan constructor yang dijalankan ketika objek TiketPelajar dibuat. 
        super("Pelajar", 25000);   //Memanggil constructor class induk (Tiket) dengan mengirimkan dua nilai, 
        // yaitu jenis tiket Pelajar dan harga Rp25.000.
    }
}

//Kesimpulan: Class TiketPelajar menggunakan inheritance agar dapat menggunakan atribut dan method dari class Tiket 
// tanpa harus membuat ulang.