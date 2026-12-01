package bab09;

import java.util.Scanner;

/**
 * Studi Kasus Terapan 9.1:
 * Sistem Modular Perhitungan Nilai Akhir, Konversi Mutu, dan Indeks Prestasi
 * Semester (IPS) Mahasiswa menggunakan Method Static (Paradigma Prosedural).
 */
public class Kasus09_SistemModularIPS {

    // Konstanta bobot penilaian (variabel static final tingkat kelas)
    static final double BOBOT_TUGAS = 0.30;
    static final double BOBOT_UTS = 0.30;
    static final double BOBOT_UAS = 0.40;

    // Method static untuk membaca input skor tervalidasi dalam rentang [min, max]
    public static double bacaSkorValid(Scanner input, String label, double min, double max) {
        double skor;
        do {
            System.out.printf("  %-18s (%.0f-%.0f): ", label, min, max);
            skor = input.nextDouble();
            if (skor < min || skor > max) {
                System.out.println("  -> Tidak valid! Masukkan nilai antara " + min + " dan " + max);
            }
        } while (skor < min || skor > max);
        return skor;
    }

    // Method static menghitung nilai akhir berbobot
    public static double hitungNilaiAkhir(double tugas, double uts, double uas) {
        return (tugas * BOBOT_TUGAS) + (uts * BOBOT_UTS) + (uas * BOBOT_UAS);
    }

    // Method static mengonversi nilai angka ke huruf mutu standar perguruan tinggi
    public static String tentukanNilaiHuruf(double nilaiAkhir) {
        if (nilaiAkhir >= 85.0) {
            return "A";
        } else if (nilaiAkhir >= 80.0) {
            return "A-";
        } else if (nilaiAkhir >= 75.0) {
            return "B+";
        } else if (nilaiAkhir >= 70.0) {
            return "B";
        } else if (nilaiAkhir >= 65.0) {
            return "B-";
        } else if (nilaiAkhir >= 60.0) {
            return "C+";
        } else if (nilaiAkhir >= 55.0) {
            return "C";
        } else if (nilaiAkhir >= 45.0) {
            return "D";
        } else {
            return "E";
        }
    }

    // Method static mengonversi huruf mutu ke bobot angka skala 4.00
    public static double konversiBobotMutu(String huruf) {
        return switch (huruf) {
            case "A"  -> 4.00;
            case "A-" -> 3.70;
            case "B+" -> 3.30;
            case "B"  -> 3.00;
            case "B-" -> 2.70;
            case "C+" -> 2.30;
            case "C"  -> 2.00;
            case "D"  -> 1.00;
            default   -> 0.00;
        };
    }

    // Method static menentukan jatah maksimal SKS semester berikutnya berdasarkan IPS
    public static int tentukanMaksSks(double ips) {
        if (ips >= 3.00) {
            return 24;
        } else if (ips >= 2.50) {
            return 21;
        } else if (ips >= 2.00) {
            return 18;
        } else {
            return 15;
        }
    }

    // Method static void mencetak ringkasan hasil akhir IPS
    public static void cetakRingkasanIPS(String nama, String nim, int totalSks,
            double totalPoinMutu, double ips) {
        int maksSksBerikutnya = tentukanMaksSks(ips);
        System.out.println("\n========================================================");
        System.out.println("         KARTU HASIL STUDI (KHS) RINGKAS");
        System.out.println("========================================================");
        System.out.printf("Nama Mahasiswa       : %s%n", nama);
        System.out.printf("NIM                  : %s%n", nim);
        System.out.printf("Total SKS Diambil    : %d SKS%n", totalSks);
        System.out.printf("Total Poin Mutu      : %.2f%n", totalPoinMutu);
        System.out.printf("Indeks Prestasi (IPS): %.2f%n", ips);
        System.out.printf("Jatah SKS Sem. Depan : Maksimal %d SKS%n", maksSksBerikutnya);
        System.out.println("========================================================");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("========================================================");
        System.out.println("   SISTEM MODULAR PERHITUNGAN NILAI AKHIR & IPS");
        System.out.println("========================================================");

        System.out.print("Nama Mahasiswa       : ");
        String namaMhs = input.nextLine();
        System.out.print("NIM                  : ");
        String nimMhs = input.nextLine();
        System.out.print("Jumlah Mata Kuliah   : ");
        int jumlahMK = input.nextInt();

        int totalSks = 0;
        double totalPoinMutu = 0.0;

        for (int i = 1; i <= jumlahMK; i++) {
            input.nextLine(); // Membersihkan sisa newline di buffer
            System.out.println("\n--- Mata Kuliah ke-" + i + " ---");
            System.out.print("  Nama Mata Kuliah   : ");
            String namaMK = input.nextLine();
            System.out.print("  Bobot SKS (1-6)    : ");
            int sks = input.nextInt();

            double nilaiTugas = bacaSkorValid(input, "Nilai Tugas", 0, 100);
            double nilaiUts = bacaSkorValid(input, "Nilai UTS", 0, 100);
            double nilaiUas = bacaSkorValid(input, "Nilai UAS", 0, 100);

            double nilaiAkhir = hitungNilaiAkhir(nilaiTugas, nilaiUts, nilaiUas);
            String huruf = tentukanNilaiHuruf(nilaiAkhir);
            double bobotMutu = konversiBobotMutu(huruf);
            double poinMutuMK = sks * bobotMutu;

            totalSks += sks;
            totalPoinMutu += poinMutuMK;

            System.out.printf("  => [%s] Akhir: %.2f | Huruf: %-2s | Mutu: %.2f | SKSxMutu: %.2f%n",
                    namaMK, nilaiAkhir, huruf, bobotMutu, poinMutuMK);
        }

        double ips = (totalSks > 0) ? (totalPoinMutu / totalSks) : 0.0;
        cetakRingkasanIPS(namaMhs, nimMhs, totalSks, totalPoinMutu, ips);

        input.close();
    }
}
