package ProjectAkhir; //Menentukan bahwa class TiketAnak berada di dalam package ProjectAkhir.

public class TiketAnak extends Tiket { //Membuat class TiketAnak yang mewarisi atribut dan method dari class induk, yaitu Tiket.

    public TiketAnak() { //Merupakan constructor yang dijalankan ketika objek TiketAnak dibuat.
        super("Anak-anak", 20000); //Memanggil constructor class induk (Tiket) dengan mengirimkan dua nilai, 
        // yaitu jenis tiket Anak-anak dan harga Rp20.000.
    }
}

//Kesimpulan: Class TiketAnak menggunakan inheritance agar dapat menggunakan atribut dan method dari class Tiket tanpa harus membuat ulang. 
// Sementara itu, super digunakan untuk memanggil constructor dari class induk.