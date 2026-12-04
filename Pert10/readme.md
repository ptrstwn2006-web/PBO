# Polymorphism Hewan (Java)

## Apa itu Polymorphism?

**Polymorphism** artinya **banyak bentuk**: perintahnya sama, tetapi hasilnya bisa berbeda.

Contoh: semua hewan disuruh **bergerak**.

- Unta bergerak dengan **berjalan**
- Salmon bergerak dengan **berenang**
- Elang bergerak dengan **terbang**

## Istilah Penting

| Istilah | Arti sederhana |
|---|---|
| **Class** | Cetakan untuk membuat objek |
| **Inheritance** | Class anak mewarisi isi class induk (`extends`) |
| **Override** | Class anak menulis ulang method milik induk |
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
| `MainHewan.java` | Tempat program dijalankan |

## Cara Kerja

1. `Hewan` punya method `bergerak()`.
2. Setiap class anak meng-override `bergerak()` dengan caranya sendiri.
3. Semua objek dimasukkan ke array `Hewan[]`.
4. Perulangan memanggil `tampilkanData()`, yang di dalamnya memanggil `bergerak()`.
5. Java otomatis memilih `bergerak()` sesuai jenis hewannya.

```java
for (Hewan h : koleksiHewan) {
    h.tampilkanData();
}
```

## Cara Menjalankan

Buka `MainHewan.java` di VS Code, lalu klik **Run**.

## Hasil Program

```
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

Dengan polymorphism, satu perintah yang sama bisa menghasilkan perilaku berbeda. Kalau mau menambah hewan jenis baru, cukup buat class anak baru.