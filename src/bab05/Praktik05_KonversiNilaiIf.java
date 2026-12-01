package bab05;

import java.util.Scanner;

/**
 * Praktik Terbimbing 5.1: Konversi Nilai Akademik & Validasi Rentang (0-100).
 * Mendemonstrasikan struktur if tunggal, if-else, tangga if-else if-else,
 * serta dilengkapi penanda titik Breakpoint untuk latihan Debugging Visual
 * (Step Over & Variables) di Apache NetBeans IDE.
 */
public class Praktik05_KonversiNilaiIf {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=======================================================");
        System.out.println("   PRAKTIK 5.1: KONVERSI NILAI & DEBUGGING BREAKPOINT  ");
        System.out.println("=======================================================");

        System.out.print("Masukkan Nama Mahasiswa      : ");
        String namaMahasiswa = input.nextLine();

        System.out.print("Masukkan Skor Akhir (0-100)  : ");
        double skorAkhir = input.nextDouble();

        System.out.print("Masukkan Kehadiran (0-100%)  : ");
        double persenKehadiran = input.nextDouble();

        // 1. Validasi kasus batas (edge-case) rentang skor & kehadiran
        // <-- PASANG BREAKPOINT 1 DI BARIS BERIKUT (klik nomor baris di NetBeans)
        if (skorAkhir < 0.0 || skorAkhir > 100.0 || persenKehadiran < 0.0 || persenKehadiran > 100.0) {
            System.out.println("\n[PERINGATAN] Input tidak valid!");
            System.out.println("Skor akhir dan persentase kehadiran harus berada pada rentang 0 sampai 100.");
            input.close();
            return;
        }

        // 2. Struktur if tunggal: peringatan kehadiran minimum 75%
        boolean peringatanKehadiran = false;
        if (persenKehadiran < 75.0) {
            peringatanKehadiran = true;
        }

        // 3. Struktur tangga if-else if-else (selaras Gambar 5.1)
        char nilaiHuruf;
        String predikat;

        // <-- PASANG BREAKPOINT 2 DI BARIS BERIKUT, lalu tekan F8 (Step Over)
        if (skorAkhir >= 85.0) {
            nilaiHuruf = 'A';
            predikat = "Sangat Baik";
        } else if (skorAkhir >= 70.0) {
            nilaiHuruf = 'B';
            predikat = "Baik";
        } else if (skorAkhir >= 55.0) {
            nilaiHuruf = 'C';
            predikat = "Cukup";
        } else if (skorAkhir >= 40.0) {
            nilaiHuruf = 'D';
            predikat = "Kurang (Mengulang)";
        } else {
            nilaiHuruf = 'E';
            predikat = "Sangat Kurang (Mengulang)";
        }

        // 4. Struktur if-else: penentuan status kelulusan mata kuliah
        String statusKelulusan;
        if (skorAkhir >= 55.0 && !peringatanKehadiran) {
            statusKelulusan = "LULUS";
        } else {
            statusKelulusan = "TIDAK LULUS / PERLU EVALUASI";
        }

        // Menampilkan hasil evaluasi
        System.out.println("\n-------------------------------------------------------");
        System.out.println("            HASIL EVALUASI NILAI MAHASISWA             ");
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-22s : %s%n", "Nama Mahasiswa", namaMahasiswa);
        System.out.printf("%-22s : %.2f%n", "Skor Akhir", skorAkhir);
        System.out.printf("%-22s : %.1f%%%n", "Kehadiran", persenKehadiran);
        System.out.printf("%-22s : %c (%s)%n", "Nilai Huruf", nilaiHuruf, predikat);
        System.out.printf("%-22s : %s%n", "Status Kelulusan", statusKelulusan);

        if (peringatanKehadiran) {
            System.out.println("Catatan                : Kehadiran di bawah batas minimal 75%.");
        }
        System.out.println("=======================================================");

        input.close();
    }
}
