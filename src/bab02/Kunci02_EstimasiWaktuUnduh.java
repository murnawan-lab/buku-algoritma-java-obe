package bab02;

/**
 * Kunci Jawaban Tugas 1 Bab 2: Implementasi Algoritma Estimasi Waktu Unduh Berkas.
 * Menerjemahkan algoritma konversi kecepatan Mbps -> MB/s dan perhitungan
 * durasi unduh (detik dan menit) sesuai pseudocode dan trace table.
 */
public class Kunci02_EstimasiWaktuUnduh {

    public static void main(String[] args) {
        // 1. TAHAP INPUT (data uji berkas installer NetBeans/SDK)
        double ukuranBerkasMB = 850.0;
        double kecepatanMbps = 40.0;

        // 2. TAHAP PROSES
        // 1 Byte = 8 bit, sehingga Mbps dibagi 8 menjadi MB/s
        double kecepatanMBps = kecepatanMbps / 8.0;
        double waktuDetik = ukuranBerkasMB / kecepatanMBps;

        // Konversi ke menit penuh dan sisa detik
        int menit = (int) (waktuDetik / 60);
        double sisaDetik = waktuDetik - (menit * 60);

        // Klasifikasi durasi unduh sederhana
        String kategori;
        if (waktuDetik <= 60) {
            kategori = "Cepat (<= 1 menit)";
        } else {
            kategori = "Menengah (> 1 menit)";
        }

        // 3. TAHAP OUTPUT
        System.out.println("================================================");
        System.out.println("       ESTIMASI WAKTU UNDUH BERKAS DIGITAL");
        System.out.println("================================================");
        System.out.println("Ukuran Berkas     : " + ukuranBerkasMB + " MB");
        System.out.println("Kecepatan Koneksi : " + kecepatanMbps + " Mbps");
        System.out.println("Kecepatan Efektif : " + kecepatanMBps + " MB/s");
        System.out.println("------------------------------------------------");
        System.out.println("Total Waktu Unduh : " + waktuDetik + " detik");
        System.out.println("Format Menit      : " + menit + " menit " + sisaDetik + " detik");
        System.out.println("Kategori Durasi   : " + kategori);
        System.out.println("================================================");
    }
}
