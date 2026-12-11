# Polymorphism Hewan (Java)

## Apa itu Polymorphism?

**Polymorphism** artinya **banyak bentuk**: perintahnya sama, tetapi hasilnya bisa berbeda.

Contoh: semua hewan disuruh **bergerak**.

- Hewan berjalan bergerak dengan **berjalan**
- Hewan berenang bergerak dengan **berenang**
- Hewan terbang bergerak dengan **terbang**

## Istilah Penting

| Istilah | Arti sederhana |
|---|---|
| **Class** | Cetakan untuk membuat objek |
| **Inheritance** | Class anak mewarisi isi class induk (`extends`) |
| **Override** | Class anak menulis ulang method milik induk |
| **Scanner** | Alat untuk membaca ketikan dari pengguna |
| **private** | Hanya bisa dipakai di class itu sendiri |
| **protected** | Bisa dipakai class itu, class anak, dan class satu package |
| **public** | Bisa dipakai dari mana saja |

## Isi Program

| File | Fungsi |
|---|---|
| `Hewan.java` | Class induk |
| `HewanBerjalan.java` | Class anak untuk hewan yang berjalan |
| `HewanBerenang.java` | Class anak untuk hewan yang berenang |
| `HewanTerbang.java` | Class anak untuk hewan yang terbang |
| `MainHewan.java` | Menerima input dan menjalankan program |

## Cara Kerja

1. Pengguna mengetik data tiga hewan.
2. `Scanner` membaca ketikan tersebut.
3. Data dipakai untuk membuat objek hewan.
4. Semua objek dimasukkan ke array `Hewan[]`.
5. Perulangan memanggil `tampilkanData()`, yang di dalamnya memanggil `bergerak()`.
6. Java otomatis memilih `bergerak()` sesuai jenis hewannya.

## Penggunaan Scanner

```java
Scanner input = new Scanner(System.in);

System.out.print("Nama Hewan  : ");
String nama1 = input.nextLine();

System.out.print("Jumlah Kaki : ");
int jumlahKaki = Integer.parseInt(input.nextLine());
```

| Kode | Fungsi |
|---|---|
| `input.nextLine()` | Membaca teks |
| `Integer.parseInt()` | Mengubah teks menjadi bilangan bulat |
| `Double.parseDouble()` | Mengubah teks menjadi bilangan desimal |
| `input.close()` | Menutup Scanner |

## Cara Menjalankan

1. Buka `MainHewan.java` di VS Code.
2. Klik **Run**.
3. Ketik data di tab **Terminal**, lalu tekan **Enter**.

> Jumlah kaki dan bentang sayap harus diisi **angka saja**.

## Contoh Hasil Program

```
=== INPUT HEWAN BERJALAN ===
Nama Hewan  : Unta
Habitat     : Padang Pasir
Jumlah Kaki : 4

=== INPUT HEWAN BERENANG ===
Nama Hewan     : Salmon
Habitat        : Laut
Organ Berenang : sirip dan ekor

=== INPUT HEWAN TERBANG ===
Nama Hewan         : Elang
Habitat            : Hutan
Bentang Sayap (cm) : 210

=== DEMO POLYMORPHISM HEWAN ===
Nama Hewan : Unta
Habitat    : Padang Pasir
Unta bergerak dengan berjalan menggunakan 4 kaki.
--------------------------------
Nama Hewan : Salmon
Habitat    : Laut
Salmon bergerak dengan berenang di air menggunakan sirip dan ekor.
--------------------------------
Nama Hewan : Elang
Habitat    : Hutan
Elang bergerak dengan terbang di udara dengan bentang sayap 210.0 cm.
--------------------------------
```

## Kesimpulan

Dengan polymorphism, satu perintah yang sama bisa menghasilkan perilaku berbeda. Scanner membuat data hewan bisa diisi sendiri saat program dijalankan.