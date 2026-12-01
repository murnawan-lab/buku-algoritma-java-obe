package bab05;

import java.util.Scanner;

/**
 * Studi Kasus Terapan 5.1: Sistem Klasifikasi Kualitas Udara (ISPU/AQI)
 * dan Kelayakan Promo Bertingkat E-Wallet.
 * Menerapkan percabangan bertingkat (if-else if-else), percabangan bersarang
 * (nested if), serta validasi ketat terhadap kasus batas (edge cases).
 */
public class Kasus05_KualitasUdaraDanPromo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("============================================================");
        System.out.println("  SISTEM KLASIFIKASI ISPU/AQI & PROMO BERTINGKAT E-WALLET   ");
        System.out.println("============================================================");

        // Tahap Input
        System.out.print("Nama Kota / Stasiun Pemantau       : ");
        String namaKota = input.nextLine();

        System.out.print("Nilai Indeks ISPU/AQI (0 - 500)    : ");
        int nilaiIspu = input.nextInt();

        System.out.print("Akun E-Wallet Terverifikasi? (true/false): ");
        boolean akunTerverifikasi = input.nextBoolean();

        System.out.print("Total Belanja Pesan-Antar (Rp)     : ");
        double totalBelanja = input.nextDouble();

        // Validasi kasus batas (edge cases) input
        if (nilaiIspu < 0 || nilaiIspu > 500) {
            System.out.println("\n[ERROR] Nilai ISPU/AQI tidak valid! Rentang resmi adalah 0 s.d. 500.");
            input.close();
            return;
        }
        if (totalBelanja <= 0.0) {
            System.out.println("\n[ERROR] Total belanja harus lebih besar dari Rp 0.");
            input.close();
            return;
        }

        // Bagian 1: Klasifikasi Kualitas Udara ISPU/AQI (bebas celah & tumpang tindih)
        String kategoriUdara;
        String rekomendasiKesehatan;
        boolean zonaWaspadaUdara = false;

        if (nilaiIspu <= 50) {
            kategoriUdara = "BAIK";
            rekomendasiKesehatan = "Aman untuk seluruh aktivitas luar ruangan.";
        } else if (nilaiIspu <= 100) {
            kategoriUdara = "SEDANG";
            rekomendasiKesehatan = "Masih dapat diterima; kelompok sensitif disarankan mengurangi aktivitas berat.";
        } else if (nilaiIspu <= 200) {
            kategoriUdara = "TIDAK SEHAT";
            rekomendasiKesehatan = "Gunakan masker medis/KN95 dan kurangi aktivitas di luar ruangan.";
            zonaWaspadaUdara = true;
        } else if (nilaiIspu <= 300) {
            kategoriUdara = "SANGAT TIDAK SEHAT";
            rekomendasiKesehatan = "Hindari aktivitas luar ruangan; manfaatkan layanan pesan-antar dari rumah.";
            zonaWaspadaUdara = true;
        } else {
            kategoriUdara = "BERBAHAYA";
            rekomendasiKesehatan = "Tetap di dalam ruangan tertutup dengan pembersih udara (air purifier).";
            zonaWaspadaUdara = true;
        }

        // Bagian 2: Kelayakan Promo Bertingkat E-Wallet (Nested if)
        String tierPromo;
        double persenCashback = 0.0;
        double maksCashback = 0.0;
        double nominalCashback = 0.0;
        double subsidiUdara = 0.0;

        if (akunTerverifikasi) {
            // Level 2: Klasifikasi tier belanja untuk akun terverifikasi (KYC)
            if (totalBelanja >= 500000.0) {
                tierPromo = "PLATINUM (Cashback 15%, maks Rp 100.000)";
                persenCashback = 0.15;
                maksCashback = 100000.0;
            } else if (totalBelanja >= 200000.0) {
                tierPromo = "GOLD (Cashback 10%, maks Rp 40.000)";
                persenCashback = 0.10;
                maksCashback = 40000.0;
            } else if (totalBelanja >= 50000.0) {
                tierPromo = "SILVER (Cashback 5%, maks Rp 10.000)";
                persenCashback = 0.05;
                maksCashback = 10000.0;
            } else {
                tierPromo = "BELUM MEMENUHI MIN. BELANJA (Min. Rp 50.000)";
            }

            // Menghitung nominal cashback dengan plafon maksimum
            nominalCashback = totalBelanja * persenCashback;
            if (nominalCashback > maksCashback) {
                nominalCashback = maksCashback;
            }

            // Level 3 (Nested if): Subsidi ekstra pesan-antar saat udara tidak sehat
            if (zonaWaspadaUdara && totalBelanja >= 50000.0) {
                subsidiUdara = 5000.0;
            }
        } else {
            tierPromo = "TIDAK LAYAK (Akun E-Wallet belum terverifikasi KYC)";
        }

        double totalManfaat = nominalCashback + subsidiUdara;
        double estimasiBayarEfektif = totalBelanja - totalManfaat;

        String statusKycTeks;
        if (akunTerverifikasi) {
            statusKycTeks = "TERVERIFIKASI";
        } else {
            statusKycTeks = "BELUM VERIFIKASI";
        }

        // Tahap Output Terformat
        System.out.println("\n============================================================");
        System.out.println("        LAPORAN KUALITAS UDARA & PROMO E-WALLET             ");
        System.out.println("============================================================");
        System.out.printf("%-26s : %s%n", "Kota / Lokasi", namaKota);
        System.out.printf("%-26s : %d (%s)%n", "Indeks ISPU / Kategori", nilaiIspu, kategoriUdara);
        System.out.printf("%-26s : %s%n", "Rekomendasi Kesehatan", rekomendasiKesehatan);
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-26s : %s%n", "Verifikasi Akun (KYC)", statusKycTeks);
        System.out.printf("%-26s : %s%n", "Tier Promo E-Wallet", tierPromo);
        System.out.printf("%-34s Rp %,14.2f%n", "Total Belanja", totalBelanja);
        System.out.printf("%-34s Rp %,14.2f%n", "Cashback Promo E-Wallet", nominalCashback);
        System.out.printf("%-34s Rp %,14.2f%n", "Subsidi Pesan-Antar (Udara Buruk)", subsidiUdara);
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-34s Rp %,14.2f%n", "Total Manfaat Hemat", totalManfaat);
        System.out.printf("%-34s Rp %,14.2f%n", "Estimasi Biaya Efektif", estimasiBayarEfektif);
        System.out.println("============================================================");

        input.close();
    }
}
