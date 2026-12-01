package bab02;

/**
 * Praktik Terbimbing 2.1: Implementasi Algoritma Tarif Ongkir Kurir E-Commerce.
 * Menerjemahkan langsung pseudocode dan flowchart (Gambar 2.2) ke kode Java
 * menggunakan nilai variabel terdefinisi agar hasil dapat dicocokkan dengan trace table.
 */
public class Praktik02_TarifOngkirKurir {

    public static void main(String[] args) {
        // 1. TAHAP INPUT (nilai uji sesuai Kasus A pada Trace Table Bab 2)
        double beratKg = 8.0;
        double jarakKm = 25.0;

        // 2. TAHAP PROSES (sesuai blok proses pada Flowchart Gambar 2.2)
        double biayaDasar = 10000 + (beratKg * 4000) + (jarakKm * 500);
        double diskon;
        double total;

        // Struktur pemilihan (selection) sesuai simbol Decision di Flowchart
        if (biayaDasar >= 50000) {
            diskon = 0.10 * biayaDasar;
            total = biayaDasar - diskon;
        } else {
            diskon = 0;
            total = biayaDasar;
        }

        // Tambahan informasi estimasi waktu tempuh kurir (rata-rata 30 km/jam)
        double estimasiMenit = (jarakKm / 30.0) * 60;

        // 3. TAHAP OUTPUT (menampilkan hasil perhitungan ke konsol)
        System.out.println("================================================");
        System.out.println("    ESTIMASI TARIF ONGKIR KURIR E-COMMERCE");
        System.out.println("================================================");
        System.out.println("Berat Paket       : " + beratKg + " kg");
        System.out.println("Jarak Pengiriman  : " + jarakKm + " km");
        System.out.println("------------------------------------------------");
        System.out.println("Biaya Dasar       : Rp " + biayaDasar);
        System.out.println("Diskon (10% >=50k): Rp " + diskon);
        System.out.println("Total Bayar       : Rp " + total);
        System.out.println("------------------------------------------------");
        System.out.println("Estimasi Waktu    : " + estimasiMenit + " menit (asumsi 30 km/jam)");
        System.out.println("================================================");
    }
}
