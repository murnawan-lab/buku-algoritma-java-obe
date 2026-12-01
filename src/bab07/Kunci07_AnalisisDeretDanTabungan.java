package bab07;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 7:
 * Analisis Deret Bilangan (Genap/Ganjil) dan Simulasi Pertumbuhan Tabungan Bulanan.
 */
public class Kunci07_AnalisisDeretDanTabungan {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("====================================================");
        System.out.println("    ANALISIS DERET & SIMULASI TABUNGAN BULANAN");
        System.out.println("====================================================");

        // Bagian A: Analisis deret bilangan 1..N dengan validasi do-while
        int batasN;
        do {
            System.out.print("Masukkan batas atas bilangan N (minimal 1): ");
            batasN = input.nextInt();
            if (batasN < 1) {
                System.out.println("-> Input tidak valid! N harus >= 1.");
            }
        } while (batasN < 1);

        int jumlahGenap = 0;
        int jumlahGanjil = 0;
        int totalGenap = 0;
        int totalGanjil = 0;

        for (int i = 1; i <= batasN; i++) {
            if (i % 2 == 0) {
                jumlahGenap++;
                totalGenap += i;
            } else {
                jumlahGanjil++;
                totalGanjil += i;
            }
        }

        System.out.println("\n--- Hasil Analisis Deret 1 s.d. " + batasN + " ---");
        System.out.printf("Bilangan Genap  : %d buah (Total = %d)%n", jumlahGenap, totalGenap);
        System.out.printf("Bilangan Ganjil : %d buah (Total = %d)%n", jumlahGanjil, totalGanjil);
        System.out.printf("Total Keseluruhan (1..%d) = %d%n", batasN, (totalGenap + totalGanjil));

        // Bagian B: Simulasi Tabungan Mahasiswa per Bulan
        System.out.println("\n--- Simulasi Pertumbuhan Tabungan ---");
        double setoranBulanan;
        do {
            System.out.print("Masukkan setoran rutin per bulan (Rp, > 0): ");
            setoranBulanan = input.nextDouble();
            if (setoranBulanan <= 0) {
                System.out.println("-> Setoran harus lebih besar dari 0.");
            }
        } while (setoranBulanan <= 0);

        int lamaBulan;
        do {
            System.out.print("Masukkan lama menabung (1 - 60 bulan): ");
            lamaBulan = input.nextInt();
            if (lamaBulan < 1 || lamaBulan > 60) {
                System.out.println("-> Lama menabung harus antara 1 sampai 60 bulan.");
            }
        } while (lamaBulan < 1 || lamaBulan > 60);

        final double BUNGA_BULANAN = 0.005; // 0,5% per bulan
        double saldo = 0.0;
        double totalSetoran = 0.0;
        double totalBunga = 0.0;

        System.out.println("\n+-------+------------------+----------------+------------------+");
        System.out.println("| Bulan |  Setoran (Rp)    |   Bunga (Rp)   | Saldo Akhir (Rp) |");
        System.out.println("+-------+------------------+----------------+------------------+");

        for (int bulan = 1; bulan <= lamaBulan; bulan++) {
            saldo += setoranBulanan;
            totalSetoran += setoranBulanan;

            double bungaBulanIni = saldo * BUNGA_BULANAN;
            saldo += bungaBulanIni;
            totalBunga += bungaBulanIni;

            System.out.printf("| %5d | %,16.2f | %,14.2f | %,16.2f |%n",
                    bulan, setoranBulanan, bungaBulanIni, saldo);
        }

        System.out.println("+-------+------------------+----------------+------------------+");
        System.out.printf("Total Setoran Pokok : Rp %,.2f%n", totalSetoran);
        System.out.printf("Total Bunga Diperoleh: Rp %,.2f%n", totalBunga);
        System.out.printf("Saldo Akhir Tabungan: Rp %,.2f%n", saldo);

        input.close();
    }
}
