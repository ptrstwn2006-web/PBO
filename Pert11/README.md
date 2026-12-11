# Latihan Pertemuan 11 - Exception Handling

Berikut jawaban dari 5 soal latihan Exception Handling menggunakan Java.

## Soal 1 - Tebak Output
Output:
```text
A
C
D
E
```
Program mencetak A terlebih dahulu. Setelah itu terjadi error karena `angka[3]` tidak ada, sebab indeks array hanya 0 sampai 2. Jadi B tidak tercetak dan program masuk ke catch untuk mencetak C. Setelah itu finally mencetak D, lalu program mencetak E.

## Soal 2 - Identifikasi Jenis Exception

Berikut jenis exception dari masing-masing kasus:

1. `ArithmeticException`, terjadi karena pembagian dilakukan dengan angka 0.
2. `NullPointerException`, terjadi karena method `length()` dipanggil pada variabel yang bernilai null.
3. `NumberFormatException`, terjadi karena teks "sepuluh" tidak bisa diubah menjadi integer.
4. `ArrayIndexOutOfBoundsException`, terjadi karena indeks 5 tidak tersedia di dalam array.

Pada soal ini hanya diminta untuk mengidentifikasi jenis exception berdasarkan kesalahan yang diberikan. Jadi, tidak perlu membuat program Java untuk soal ini.

## Soal 3 - Debugging
Ada dua kesalahan pada kode awal. Pertama, posisi catch salah karena `Exception` ditulis sebelum `InputMismatchException`. Catch yang lebih umum harus diletakkan setelah catch yang lebih khusus. Kedua, input yang salah belum dibuang, sehingga program bisa terus membaca input yang sama.

Perbaikannya adalah menempatkan `InputMismatchException` lebih dahulu dan menambahkan `sc.next()` untuk membuang input yang salah. Program akan meminta input lagi sampai umur dimasukkan dalam bentuk angka.

## Soal 4 - Throw dan Throws
Method `tarikSaldo()` menggunakan `throws Exception` untuk memberi tahu bahwa method bisa menghasilkan exception. Perintah `throw` digunakan jika jumlah penarikan tidak valid atau saldo tidak mencukupi. Kalau terjadi error, pesan ditampilkan melalui `e.getMessage()`.

Contoh pengujian menggunakan saldo 50000 dan penarikan 100000, sehingga muncul pesan `Saldo tidak mencukupi`.

## Soal 5 - Multi-catch, Loop, dan Finally
Program meminta dua bilangan bulat, lalu menghitung pembagiannya. Multi-catch digunakan untuk menangani `InputMismatchException` dan `ArithmeticException`. Jika input bukan angka, input yang salah dibuang dan program meminta ulang. Jika pembagi bernilai 0, program juga meminta input ulang.

Blok finally selalu mencetak `--- Proses pengecekan selesai ---` pada setiap percobaan, baik berhasil maupun terjadi exception.

## Cara Menjalankan
Pastikan Java sudah terpasang. Buka terminal pada folder ini, lalu jalankan salah satu contoh berikut:

```bash
javac Soal1.java
java Soal1
```

Ganti `Soal1` dengan `Soal2`, `Soal3`, `Soal4`, atau `Soal5` untuk menjalankan soal lainnya.