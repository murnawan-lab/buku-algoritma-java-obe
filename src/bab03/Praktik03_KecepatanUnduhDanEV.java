package bab03;

/**
 * Praktik Terbimbing 3.1: Kalkulator Kecepatan Unduh (Mbps -> MB/s)
 * & Estimasi Biaya Pengisian Daya Kendaraan Listrik (EV).
 * Mendemonstrasikan 8 tipe data primitif, konstanta final, literal underscore,
 * explicit casting untuk mencegah jebakan int / int, serta wawasan singkat var.
 */
public class Praktik03_KecepatanUnduhDanEV {

    public static void main(String[] args) {
        // 1. Konstanta (final + UPPER_SNAKE_CASE)
        final int BIT_PER_BYTE = 8;
        final double TARIF_SPKLU_PER_KWH = 2466.78;
        final double DISKON_ANGGOTA = 0.05;

        // 2. Demonstrasi 8 tipe data primitif Java dalam konteks nyata
        byte jumlahPortTersedia = 4;                  // rentang kecil (-128..127)
        short teganganListrikVolt = 220;              // rentang menengah (-32.768..32.767)
        int kecepatanInternetMbps = 100;              // bilangan bulat umum
        long ukuranFileByte = 4_294_967_296L;         // 4 GiB (> batas maks int, wajib akhiran L)
        float efisiensiCharger = 0.90f;               // presisi tunggal (wajib akhiran f)
        double kapasitasBateraiKWh = 44.5;            // presisi ganda untuk kalkulasi utama
        char golonganTarif = 'R';                     // karakter tunggal (petik tunggal)
        boolean anggotaTerdaftar = true;              // nilai kebenaran true/false

        // Wawasan Java modern (Java 10+): inferensi tipe lokal dengan var
        var judulLaporan = "KALKULATOR KECEPATAN UNDUH & PENGISIAN DAYA EV";

        // 3. Perbandingan jebakan pembagian int/int vs explicit casting
        int kecepatanBulatSalah = kecepatanInternetMbps / BIT_PER_BYTE;            // 100 / 8 = 12 (hilang 0.5)
        double kecepatanMBpsAkurat = (double) kecepatanInternetMbps / BIT_PER_BYTE; // 100.0 / 8 = 12.5 MB/s

        // Konversi ukuran berkas dari Byte ke Megabyte (1 MB = 1.000.000 Byte desimal)
        double ukuranFileMB = (double) ukuranFileByte / 1_000_000.0;
        double estimasiUnduhDetik = ukuranFileMB / kecepatanMBpsAkurat;

        // 4. Perhitungan energi & biaya pengisian daya EV dari 20% ke 80%
        double persenTambah = 0.60;
        double energiBateraiKWh = kapasitasBateraiKWh * persenTambah;
        // Widening otomatis: float (efisiensiCharger) dinaikkan ke double saat operasi
        double energiDariGridKWh = energiBateraiKWh / efisiensiCharger;
        double biayaKotor = energiDariGridKWh * TARIF_SPKLU_PER_KWH;
        double potongan = anggotaTerdaftar ? (biayaKotor * DISKON_ANGGOTA) : 0.0;
        double totalBiayaExact = biayaKotor - potongan;

        // Narrowing casting eksplisit dari double ke int (pembulatan ke bawah ke Rupiah bulat)
        int totalBiayaRupiahBulat = (int) totalBiayaExact;

        // 5. Menampilkan hasil ke konsol
        System.out.println("==========================================================");
        System.out.println("   " + judulLaporan);
        System.out.println("==========================================================");
        System.out.println("[A] BAGIAN KECEPATAN UNDUH (Mbps -> MB/s)");
        System.out.println("Kecepatan Paket       : " + kecepatanInternetMbps + " Mbps");
        System.out.println("Hasil int / int       : " + kecepatanBulatSalah + " MB/s (SALAH: pecahan terpotong!)");
        System.out.println("Hasil (double) cast   : " + kecepatanMBpsAkurat + " MB/s (AKURAT)");
        System.out.println("Ukuran Berkas (long)  : " + ukuranFileByte + " Byte (" + ukuranFileMB + " MB)");
        System.out.println("Estimasi Waktu Unduh  : " + estimasiUnduhDetik + " detik");
        System.out.println("----------------------------------------------------------");
        System.out.println("[B] BAGIAN ESTIMASI PENGISIAN DAYA EV (20% -> 80%)");
        System.out.println("Jumlah Port / Tegangan: " + jumlahPortTersedia + " port / " + teganganListrikVolt + " V");
        System.out.println("Golongan / Anggota    : '" + golonganTarif + "' / " + anggotaTerdaftar);
        System.out.println("Kapasitas Baterai     : " + kapasitasBateraiKWh + " kWh");
        System.out.println("Energi Masuk Baterai  : " + energiBateraiKWh + " kWh");
        System.out.println("Energi Grid (ef. 90%) : " + energiDariGridKWh + " kWh");
        System.out.println("Biaya Kotor           : Rp " + biayaKotor);
        System.out.println("Diskon Anggota (5%)   : Rp " + potongan);
        System.out.println("Total Biaya (double)  : Rp " + totalBiayaExact);
        System.out.println("Total Bulat (int cast): Rp " + totalBiayaRupiahBulat);
        System.out.println("==========================================================");
    }
}
