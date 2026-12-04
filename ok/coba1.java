package ok;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class coba1 {

    enum JenisKelamin {
        JANTAN("Jantan"),
        BETINA("Betina");

        private final String label;
        JenisKelamin(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    enum Kategori {
        MAMALIA("Mamalia"),
        BURUNG("Burung"),
        REPTIL("Reptil"),
        AMFIBI("Amfibi"),
        IKAN("Ikan");

        private final String label;
        Kategori(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    enum StatusKesehatan {
        SEHAT("Sehat"),
        PEMANTAUAN("Dalam Pemantauan"),
        SAKIT("Sakit"),
        KRITIS("Kritis");

        private final String label;
        StatusKesehatan(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    static class CatatanKesehatan {
        private final LocalDate tanggal;
        private final double berat;
        private final double suhu;
        private final StatusKesehatan status;
        private final String keluhan;
        private final String tindakan;

        CatatanKesehatan(double berat, double suhu, StatusKesehatan status,
                         String keluhan, String tindakan) {
            this.tanggal = LocalDate.now();
            this.berat = berat;
            this.suhu = suhu;
            this.status = status;
            this.keluhan = keluhan;
            this.tindakan = tindakan;
        }

        void tampilkan() {
            System.out.println("  Tanggal  : " + tanggal.format(FORMAT_TANGGAL));
            System.out.println("  Berat    : " + berat + " kg");
            System.out.println("  Suhu     : " + suhu + " C");
            System.out.println("  Status   : " + status);
            System.out.println("  Keluhan  : " + keluhan);
            System.out.println("  Tindakan : " + tindakan);
        }
    }

    static class Hewan {
        private final String id;
        private String nama;
        private String spesies;
        private Kategori kategori;
        private JenisKelamin kelamin;
        private int umur;
        private double berat;
        private String makanan;
        private String idKandang;
        private StatusKesehatan status;
        private int jumlahMakan;
        private final List<CatatanKesehatan> riwayat = new ArrayList<>();

        Hewan(String id, String nama, String spesies, Kategori kategori,
              JenisKelamin kelamin, int umur, double berat,
              String makanan, String idKandang) {
            this.id = id;
            this.nama = nama;
            this.spesies = spesies;
            this.kategori = kategori;
            this.kelamin = kelamin;
            this.umur = umur;
            this.berat = berat;
            this.makanan = makanan;
            this.idKandang = idKandang;
            this.status = StatusKesehatan.SEHAT;
        }

        String kelompokUmur() {
            if (umur <= 2) {
                return "Anak";
            } else if (umur <= 5) {
                return "Remaja";
            } else if (umur <= 15) {
                return "Dewasa";
            }
            return "Tua";
        }

        void tambahCatatan(CatatanKesehatan catatan) {
            riwayat.add(catatan);
            berat = catatan.berat;
            status = catatan.status;
        }

        void tampilkanDetail() {
            garis();
            System.out.println("ID            : " + id);
            System.out.println("Nama          : " + nama);
            System.out.println("Spesies       : " + spesies);
            System.out.println("Kategori      : " + kategori);
            System.out.println("Jenis Kelamin : " + kelamin);
            System.out.println("Umur          : " + umur + " tahun (" + kelompokUmur() + ")");
            System.out.println("Berat         : " + berat + " kg");
            System.out.println("Makanan       : " + makanan);
            System.out.println("Kandang       : " + idKandang);
            System.out.println("Kesehatan     : " + status);
            System.out.println("Diberi makan  : " + jumlahMakan + " kali");
            garis();
        }

        String baris() {
            return String.format("%-6s %-12s %-18s %-8s %-7s %4d  %-16s %-5s",
                    id, potong(nama, 12), potong(spesies, 18), kategori,
                    kelamin, umur, status, idKandang);
        }
    }

    static class Kandang {
        private final String id;
        private final String nama;
        private final int kapasitas;
        private boolean bersih = true;

        Kandang(String id, String nama, int kapasitas) {
            this.id = id;
            this.nama = nama;
            this.kapasitas = kapasitas;
        }
    }

    static class Tiket {
        private final String pembeli;
        private final int dewasa;
        private final int anak;
        private final long total;

        Tiket(String pembeli, int dewasa, int anak, long total) {
            this.pembeli = pembeli;
            this.dewasa = dewasa;
            this.anak = anak;
            this.total = total;
        }
    }

    private static final DateTimeFormatter FORMAT_TANGGAL =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final long HARGA_DEWASA = 50000;
    private static final long HARGA_ANAK = 30000;

    private static final Scanner input = new Scanner(System.in);
    private static final List<Hewan> daftarHewan = new ArrayList<>();
    private static final List<Kandang> daftarKandang = new ArrayList<>();
    private static final List<Tiket> daftarTiket = new ArrayList<>();

    private static int nomorHewan = 1;
    private static int nomorKandang = 1;

    public static void main(String[] args) {
        isiDataAwal();
        boolean jalan = true;
        while (jalan) {
            judul("KEBUN BINATANG NUSANTARA");
            System.out.println("1. Menu Data Hewan");
            System.out.println("2. Menu Kesehatan Hewan");
            System.out.println("3. Menu Pakan Hewan");
            System.out.println("4. Menu Kandang");
            System.out.println("5. Menu Tiket Pengunjung");
            System.out.println("6. Menu Laporan");
            System.out.println("0. Keluar");
            int pilih = bacaInt("Pilih menu: ", 0, 6);
            switch (pilih) {
                case 1 -> menuHewan();
                case 2 -> menuKesehatan();
                case 3 -> menuPakan();
                case 4 -> menuKandang();
                case 5 -> menuTiket();
                case 6 -> menuLaporan();
                default -> {
                    jalan = false;
                    System.out.println("Terima kasih telah menggunakan program ini!");
                }
            }
        }
    }

    private static void isiDataAwal() {
        tambahKandang("Savana", 5);
        tambahKandang("Aviari", 10);
        tambahKandang("Rumah Reptil", 6);
        tambahKandang("Kolam", 15);

        tambahHewan("Leo", "Singa Afrika", Kategori.MAMALIA,
                JenisKelamin.JANTAN, 7, 190, "Daging", "K001");
        tambahHewan("Nala", "Singa Afrika", Kategori.MAMALIA,
                JenisKelamin.BETINA, 5, 130, "Daging", "K001");
        tambahHewan("Rio", "Kakatua", Kategori.BURUNG,
                JenisKelamin.JANTAN, 3, 0.9, "Biji-bijian", "K002");
        tambahHewan("Komo", "Komodo", Kategori.REPTIL,
                JenisKelamin.JANTAN, 12, 70, "Daging", "K003");
        tambahHewan("Mimi", "Arwana", Kategori.IKAN,
                JenisKelamin.BETINA, 2, 3, "Serangga", "K004");

    }

    private static void tambahKandang(String nama, int kapasitas) {
        String id = String.format("K%03d", nomorKandang++);
        daftarKandang.add(new Kandang(id, nama, kapasitas));
    }

    private static void tambahHewan(String nama, String spesies, Kategori kategori,
                                    JenisKelamin kelamin, int umur, double berat,
                                    String makanan, String idKandang) {
        String id = String.format("H%03d", nomorHewan++);
        daftarHewan.add(new Hewan(id, nama, spesies, kategori, kelamin,
                umur, berat, makanan, idKandang));
    }

    private static void menuHewan() {
        int pilih;
        do {
            judul("MENU DATA HEWAN");
            System.out.println("1. Tambah Hewan");
            System.out.println("2. Lihat Semua Hewan");
            System.out.println("3. Lihat Detail Hewan");
            System.out.println("4. Cari Hewan");
            System.out.println("5. Ubah Data Hewan");
            System.out.println("6. Hapus Hewan");
            System.out.println("7. Urutkan Hewan");
            System.out.println("8. Filter Jenis Kelamin");
            System.out.println("9. Filter Kategori");
            System.out.println("0. Kembali");
            pilih = bacaInt("Pilih: ", 0, 9);
            switch (pilih) {
                case 1 -> inputHewanBaru();
                case 2 -> tampilkanTabel(daftarHewan);
                case 3 -> detailHewan();
                case 4 -> cariHewan();
                case 5 -> ubahHewan();
                case 6 -> hapusHewan();
                case 7 -> urutkanHewan();
                case 8 -> filterKelamin();
                case 9 -> filterKategori();
                default -> { }
            }
        } while (pilih != 0);
    }

    private static void inputHewanBaru() {
        judul("TAMBAH HEWAN BARU");
        if (!adaKandangKosong()) {
            System.out.println("Semua kandang penuh. Tambahkan kandang baru dulu.");
            return;
        }
        String nama = bacaTeks("Nama hewan    : ");
        String spesies = bacaTeks("Spesies       : ");
        Kategori kategori = pilihKategori();
        JenisKelamin kelamin = pilihKelamin();
        int umur = bacaInt("Umur (tahun)  : ", 0, 200);
        double berat = bacaDouble("Berat (kg)    : ", 0.01, 10000);
        String makanan = bacaTeks("Makanan       : ");
        Kandang kandang = pilihKandang();
        tambahHewan(nama, spesies, kategori, kelamin, umur, berat, makanan, kandang.id);
        Hewan baru = daftarHewan.get(daftarHewan.size() - 1);
        System.out.println("Hewan berhasil ditambahkan dengan ID " + baru.id);
        if (bacaYaTidak("Input data kesehatan sekarang? (y/n): ")) {
            isiKesehatan(baru);
        }
    }

    private static void tampilkanTabel(List<Hewan> data) {
        if (data.isEmpty()) {
            System.out.println("Tidak ada data hewan.");
            return;
        }
        System.out.println();
        System.out.println(String.format("%-6s %-12s %-18s %-8s %-7s %4s  %-16s %-5s",
                "ID", "NAMA", "SPESIES", "KATEGORI", "KELAMIN", "UMUR",
                "KESEHATAN", "KDG"));
        System.out.println("-".repeat(85));
        for (Hewan h : data) {
            System.out.println(h.baris());
        }
        System.out.println("-".repeat(85));
        System.out.println("Total: " + data.size() + " hewan");
    }

    private static void detailHewan() {
        Hewan h = mintaHewan();
        if (h != null) {
            h.tampilkanDetail();
        }
    }

    private static void cariHewan() {
        String kata = bacaTeks("Masukkan nama atau spesies: ").toLowerCase();
        List<Hewan> hasil = new ArrayList<>();
        for (Hewan h : daftarHewan) {
            if (h.nama.toLowerCase().contains(kata)
                    || h.spesies.toLowerCase().contains(kata)) {
                hasil.add(h);
            }
        }
        tampilkanTabel(hasil);
    }

    private static void ubahHewan() {
        Hewan h = mintaHewan();
        if (h == null) {
            return;
        }
        h.tampilkanDetail();
        System.out.println("1. Nama");
        System.out.println("2. Spesies");
        System.out.println("3. Kategori");
        System.out.println("4. Jenis Kelamin");
        System.out.println("5. Umur");
        System.out.println("6. Berat");
        System.out.println("7. Makanan");
        System.out.println("8. Pindah Kandang");
        System.out.println("0. Batal");
        int pilih = bacaInt("Data yang diubah: ", 0, 8);
        switch (pilih) {
            case 1: h.nama = bacaTeks("Nama baru: "); break;
            case 2: h.spesies = bacaTeks("Spesies baru: "); break;
            case 3: h.kategori = pilihKategori(); break;
            case 4: h.kelamin = pilihKelamin(); break;
            case 5: h.umur = bacaInt("Umur baru: ", 0, 200); break;
            case 6: h.berat = bacaDouble("Berat baru (kg): ", 0.01, 10000); break;
            case 7: h.makanan = bacaTeks("Makanan baru: "); break;
            case 8:
                if (!adaKandangKosong()) {
                    System.out.println("Tidak ada kandang yang kosong.");
                    return;
                }
                h.idKandang = pilihKandang().id;
                break;
            default:
                System.out.println("Perubahan dibatalkan.");
                return;
        }
        System.out.println("Data berhasil diubah.");
    }

    private static void hapusHewan() {
        Hewan h = mintaHewan();
        if (h == null) {
            return;
        }
        h.tampilkanDetail();
        if (bacaYaTidak("Yakin ingin menghapus? (y/n): ")) {
            daftarHewan.remove(h);
            System.out.println("Hewan berhasil dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    private static void urutkanHewan() {
        System.out.println("1. Berdasarkan Nama");
        System.out.println("2. Berdasarkan Umur (muda ke tua)");
        System.out.println("3. Berdasarkan Berat (ringan ke berat)");
        int pilih = bacaInt("Pilih: ", 1, 3);
        List<Hewan> salinan = new ArrayList<>(daftarHewan);
        switch (pilih) {
            case 1 -> salinan.sort(Comparator.comparing((Hewan h) -> h.nama.toLowerCase()));
            case 2 -> salinan.sort(Comparator.comparingInt((Hewan h) -> h.umur));
            case 3 -> salinan.sort(Comparator.comparingDouble((Hewan h) -> h.berat));
            default -> { }
        }
        tampilkanTabel(salinan);
    }

    private static void filterKelamin() {
        JenisKelamin kelamin = pilihKelamin();
        List<Hewan> hasil = new ArrayList<>();
        for (Hewan h : daftarHewan) {
            if (h.kelamin == kelamin) {
                hasil.add(h);
            }
        }
        tampilkanTabel(hasil);
    }

    private static void filterKategori() {
        Kategori kategori = pilihKategori();
        List<Hewan> hasil = new ArrayList<>();
        for (Hewan h : daftarHewan) {
            if (h.kategori == kategori) {
                hasil.add(h);
            }
        }
        tampilkanTabel(hasil);
    }

    private static void menuKesehatan() {
        int pilih;
        do {
            judul("MENU KESEHATAN HEWAN");
            System.out.println("1. Input Pemeriksaan Kesehatan");
            System.out.println("2. Lihat Riwayat Kesehatan");
            System.out.println("3. Daftar Hewan Tidak Sehat");
            System.out.println("0. Kembali");
            pilih = bacaInt("Pilih: ", 0, 3);
            switch (pilih) {
                case 1 -> {
                    Hewan h = mintaHewan();
                    if (h != null) {
                        isiKesehatan(h);
                    }
                }
                case 2 -> lihatRiwayat();
                case 3 -> tampilkanTabel(hewanTidakSehat());
                default -> { }
            }
        } while (pilih != 0);
    }

    private static void isiKesehatan(Hewan h) {
        judul("PEMERIKSAAN: " + h.nama + " (" + h.spesies + ")");
        double berat = bacaDouble("Berat saat ini (kg) : ", 0.01, 10000);
        double suhu = bacaDouble("Suhu tubuh (C)      : ", 0, 50);
        System.out.println("Status kesehatan:");
        StatusKesehatan[] pilihan = StatusKesehatan.values();
        for (int i = 0; i < pilihan.length; i++) {
            System.out.println((i + 1) + ". " + pilihan[i]);
        }
        StatusKesehatan status = pilihan[bacaInt("Pilih status: ", 1, pilihan.length) - 1];
        String keluhan = bacaTeks("Keluhan (- jika tidak ada)  : ");
        String tindakan = bacaTeks("Tindakan (- jika tidak ada) : ");
        double beratLama = h.berat;
        h.tambahCatatan(new CatatanKesehatan(berat, suhu, status, keluhan, tindakan));
        System.out.println("Data kesehatan berhasil disimpan.");
        if (berat < beratLama * 0.9) {
            System.out.println("PERINGATAN: berat badan turun lebih dari 10%!");
        }
        if (status == StatusKesehatan.KRITIS) {
            System.out.println("PERINGATAN: segera hubungi dokter hewan!");
        }
    }

    private static void lihatRiwayat() {
        Hewan h = mintaHewan();
        if (h == null) {
            return;
        }
        judul("RIWAYAT KESEHATAN " + h.nama);
        if (h.riwayat.isEmpty()) {
            System.out.println("Belum ada catatan pemeriksaan.");
            return;
        }
        int nomor = 1;
        for (CatatanKesehatan c : h.riwayat) {
            System.out.println("Pemeriksaan ke-" + nomor++);
            c.tampilkan();
            garis();
        }
    }

    private static List<Hewan> hewanTidakSehat() {
        List<Hewan> hasil = new ArrayList<>();
        for (Hewan h : daftarHewan) {
            if (h.status != StatusKesehatan.SEHAT) {
                hasil.add(h);
            }
        }
        return hasil;
    }

    private static void menuPakan() {
        int pilih;
        do {
            judul("MENU PAKAN HEWAN");
            System.out.println("1. Beri Makan Satu Hewan");
            System.out.println("2. Beri Makan Semua Hewan");
            System.out.println("3. Lihat Jadwal Pakan");
            System.out.println("0. Kembali");
            pilih = bacaInt("Pilih: ", 0, 3);
            switch (pilih) {
                case 1 -> {
                    Hewan h = mintaHewan();
                    if (h != null) {
                        beriMakan(h);
                    }
                }
                case 2 -> {
                    for (Hewan h : daftarHewan) {
                        beriMakan(h);
                    }
                    if (daftarHewan.isEmpty()) {
                        System.out.println("Belum ada hewan.");
                    }
                }
                case 3 -> jadwalPakan();
                default -> { }
            }
        } while (pilih != 0);
    }

    private static void beriMakan(Hewan h) {
        h.jumlahMakan++;
        System.out.println(h.nama + " sudah diberi makan " + h.makanan
                + " (total " + h.jumlahMakan + " kali).");
    }

    private static void jadwalPakan() {
        System.out.println(String.format("%-6s %-12s %-15s %-20s",
                "ID", "NAMA", "MAKANAN", "JADWAL"));
        System.out.println("-".repeat(55));
        for (Hewan h : daftarHewan) {
            System.out.println(String.format("%-6s %-12s %-15s %-20s",
                    h.id, potong(h.nama, 12), potong(h.makanan, 15),
                    jadwalUntuk(h.kategori)));
        }
    }

    private static String jadwalUntuk(Kategori kategori) {
        return switch (kategori) {
            case MAMALIA -> "08.00 dan 16.00";
            case BURUNG -> "07.00, 12.00, 17.00";
            case REPTIL -> "10.00";
            case AMFIBI -> "18.00";
            case IKAN -> "09.00 dan 15.00";
        };
    }

    // ===================== MENU KANDANG =====================
    private static void menuKandang() {
        int pilih;
        do {
            judul("MENU KANDANG");
            System.out.println("1. Lihat Semua Kandang");
            System.out.println("2. Tambah Kandang");
            System.out.println("3. Lihat Penghuni Kandang");
            System.out.println("4. Bersihkan Kandang");
            System.out.println("5. Tandai Kandang Kotor");
            System.out.println("0. Kembali");
            pilih = bacaInt("Pilih: ", 0, 5);
            switch (pilih) {
                case 1 -> tampilkanKandang();
                case 2 -> {
                    String nama = bacaTeks("Nama kandang: ");
                    int kapasitas = bacaInt("Kapasitas   : ", 1, 1000);
                    tambahKandang(nama, kapasitas);
                    System.out.println("Kandang berhasil ditambahkan.");
                }
                case 3 -> lihatPenghuni();
                case 4 -> ubahKebersihan(true);
                case 5 -> ubahKebersihan(false);
                default -> { }
            }
        } while (pilih != 0);
    }

    private static void tampilkanKandang() {
        System.out.println(String.format("%-6s %-18s %-10s %-8s",
                "ID", "NAMA", "ISI", "KONDISI"));
        System.out.println("-".repeat(45));
        for (Kandang k : daftarKandang) {
            System.out.println(String.format("%-6s %-18s %-10s %-8s",
                    k.id, potong(k.nama, 18),
                    jumlahPenghuni(k.id) + "/" + k.kapasitas,
                    k.bersih ? "Bersih" : "Kotor"));
        }
    }

    private static void lihatPenghuni() {
        Kandang k = mintaKandang();
        if (k == null) {
            return;
        }
        List<Hewan> penghuni = new ArrayList<>();
        for (Hewan h : daftarHewan) {
            if (h.idKandang.equals(k.id)) {
                penghuni.add(h);
            }
        }
        System.out.println("Penghuni kandang " + k.nama + ":");
        tampilkanTabel(penghuni);
    }

    private static void ubahKebersihan(boolean bersih) {
        Kandang k = mintaKandang();
        if (k != null) {
            k.bersih = bersih;
            System.out.println("Kandang " + k.nama + " sekarang "
                    + (bersih ? "bersih." : "kotor."));
        }
    }

    private static int jumlahPenghuni(String idKandang) {
        int jumlah = 0;
        for (Hewan h : daftarHewan) {
            if (h.idKandang.equals(idKandang)) {
                jumlah++;
            }
        }
        return jumlah;
    }

    private static boolean adaKandangKosong() {
        for (Kandang k : daftarKandang) {
            if (jumlahPenghuni(k.id) < k.kapasitas) {
                return true;
            }
        }
        return false;
    }

    private static Kandang cariKandang(String id) {
        for (Kandang k : daftarKandang) {
            if (k.id.equalsIgnoreCase(id)) {
                return k;
            }
        }
        return null;
    }

    private static Kandang mintaKandang() {
        tampilkanKandang();
        Kandang k = cariKandang(bacaTeks("Masukkan ID kandang: "));
        if (k == null) {
            System.out.println("Kandang tidak ditemukan.");
        }
        return k;
    }

    private static Kandang pilihKandang() {
        while (true) {
            Kandang k = mintaKandang();
            if (k != null && jumlahPenghuni(k.id) < k.kapasitas) {
                return k;
            }
            if (k != null) {
                System.out.println("Kandang penuh, pilih kandang lain.");
            }
        }
    }

    private static void menuTiket() {
        int pilih;
        do {
            judul("MENU TIKET PENGUNJUNG");
            System.out.println("1. Beli Tiket");
            System.out.println("2. Lihat Penjualan");
            System.out.println("0. Kembali");
            pilih = bacaInt("Pilih: ", 0, 2);
            if (pilih == 1) {
                beliTiket();
            } else if (pilih == 2) {
                lihatPenjualan();
            }
        } while (pilih != 0);
    }

    private static void beliTiket() {
        System.out.println("Harga dewasa: Rp" + HARGA_DEWASA);
        System.out.println("Harga anak  : Rp" + HARGA_ANAK);
        String nama = bacaTeks("Nama pembeli : ");
        int dewasa = bacaInt("Tiket dewasa : ", 0, 500);
        int anak = bacaInt("Tiket anak   : ", 0, 500);
        if (dewasa + anak == 0) {
            System.out.println("Tidak ada tiket yang dibeli.");
            return;
        }
        long total = dewasa * HARGA_DEWASA + anak * HARGA_ANAK;
        if (dewasa + anak >= 10) {
            long diskon = total / 10;
            total -= diskon;
            System.out.println("Diskon rombongan 10%: Rp" + diskon);
        }
        System.out.println("Total bayar  : Rp" + total);
        long bayar = bacaInt("Uang dibayar (0 untuk batal): ", 0, 1000000000);
        while (bayar != 0 && bayar < total) {
            System.out.println("Uang kurang.");
            bayar = bacaInt("Uang dibayar (0 untuk batal): ", 0, 1000000000);
        }
        if (bayar == 0) {
            System.out.println("Transaksi dibatalkan.");
            return;
        }
        daftarTiket.add(new Tiket(nama, dewasa, anak, total));
        System.out.println("Kembalian    : Rp" + (bayar - total));
        System.out.println("Selamat berkunjung, " + nama + "!");
    }

    private static void lihatPenjualan() {
        if (daftarTiket.isEmpty()) {
            System.out.println("Belum ada penjualan tiket.");
            return;
        }
        for (Tiket t : daftarTiket) {
            System.out.println(t.pembeli + " | dewasa: " + t.dewasa
                    + " | anak: " + t.anak + " | Rp" + t.total);
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan());
    }

    private static long totalPendapatan() {
        long total = 0;
        for (Tiket t : daftarTiket) {
            total += t.total;
        }
        return total;
    }

    private static void menuLaporan() {
        judul("LAPORAN KEBUN BINATANG");
        System.out.println("Tanggal          : " + LocalDate.now().format(FORMAT_TANGGAL));
        System.out.println("Jumlah hewan     : " + daftarHewan.size());
        System.out.println("Jumlah kandang   : " + daftarKandang.size());
        System.out.println("Pendapatan tiket : Rp" + totalPendapatan());

        Map<String, Integer> perKategori = new LinkedHashMap<>();
        Map<String, Integer> perKelamin = new LinkedHashMap<>();
        Map<String, Integer> perUmur = new LinkedHashMap<>();
        Map<String, Integer> perStatus = new LinkedHashMap<>();
        int totalUmur = 0;
        Hewan tertua = null;
        for (Hewan h : daftarHewan) {
            perKategori.merge(h.kategori.toString(), 1, Integer::sum);
            perKelamin.merge(h.kelamin.toString(), 1, Integer::sum);
            perUmur.merge(h.kelompokUmur(), 1, Integer::sum);
            perStatus.merge(h.status.toString(), 1, Integer::sum);
            totalUmur += h.umur;
            if (tertua == null || h.umur > tertua.umur) {
                tertua = h;
            }
        }
        cetakStatistik("Berdasarkan Kategori", perKategori);
        cetakStatistik("Berdasarkan Jenis Kelamin", perKelamin);
        cetakStatistik("Berdasarkan Kelompok Umur", perUmur);
        cetakStatistik("Berdasarkan Kesehatan", perStatus);
        if (tertua != null) {
            double rata = (double) totalUmur / daftarHewan.size();
            System.out.printf("%nRata-rata umur : %.1f tahun%n", rata);
            System.out.println("Hewan tertua   : " + tertua.nama + " (" + tertua.umur + " tahun)");
        }
    }

    private static void cetakStatistik(String nama, Map<String, Integer> data) {
        System.out.println();
        System.out.println(nama + ":");
        if (data.isEmpty()) {
            System.out.println("  (kosong)");
        }
        for (Map.Entry<String, Integer> e : data.entrySet()) {
            System.out.printf("  %-18s : %d %s%n",
                    e.getKey(), e.getValue(), "*".repeat(Math.min(e.getValue(), 40)));
        }
    }

    private static Hewan mintaHewan() {
        if (daftarHewan.isEmpty()) {
            System.out.println("Belum ada data hewan.");
            return null;
        }
        tampilkanTabel(daftarHewan);
        String id = bacaTeks("Masukkan ID hewan: ");
        for (Hewan h : daftarHewan) {
            if (h.id.equalsIgnoreCase(id)) {
                return h;
            }
        }
        System.out.println("Hewan tidak ditemukan.");
        return null;
    }

    private static Kategori pilihKategori() {
        Kategori[] pilihan = Kategori.values();
        System.out.println("Kategori:");
        for (int i = 0; i < pilihan.length; i++) {
            System.out.println((i + 1) + ". " + pilihan[i]);
        }
        return pilihan[bacaInt("Pilih kategori: ", 1, pilihan.length) - 1];
    }

    private static JenisKelamin pilihKelamin() {
        System.out.println("Jenis kelamin: 1. Jantan  2. Betina");
        int pilih = bacaInt("Pilih: ", 1, 2);
        return pilih == 1 ? JenisKelamin.JANTAN : JenisKelamin.BETINA;
    }

    private static String bacaBaris(String pesan) {
        System.out.print(pesan);
        if (!input.hasNextLine()) {
            System.out.println("\nInput ditutup. Program selesai.");
            System.exit(0);
        }
        return input.nextLine().trim();
    }

    private static String bacaTeks(String pesan) {
        while (true) {
            String teks = bacaBaris(pesan);
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println("Input tidak boleh kosong.");
        }
    }

    private static int bacaInt(String pesan, int min, int max) {
        while (true) {
            try {
                int nilai = Integer.parseInt(bacaBaris(pesan));
                if (nilai >= min && nilai <= max) {
                    return nilai;
                }
                System.out.println("Masukkan angka " + min + " sampai " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat.");
            }
        }
    }

    private static double bacaDouble(String pesan, double min, double max) {
        while (true) {
            try {
                double nilai = Double.parseDouble(bacaBaris(pesan).replace(',', '.'));
                if (nilai >= min && nilai <= max) {
                    return nilai;
                }
                System.out.println("Masukkan angka " + min + " sampai " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    private static boolean bacaYaTidak(String pesan) {
        while (true) {
            String jawab = bacaBaris(pesan);
            if (jawab.equalsIgnoreCase("y")) {
                return true;
            }
            if (jawab.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Ketik y atau n.");
        }
    }

    private static String potong(String teks, int panjang) {
        return teks.length() <= panjang ? teks : teks.substring(0, panjang - 1) + ".";
    }

    private static void judul(String teks) {
        System.out.println();
        System.out.println("=".repeat(45));
        System.out.println("  " + teks);
        System.out.println("=".repeat(45));
    }

    private static void garis() {
        System.out.println("-".repeat(45));
    }
}