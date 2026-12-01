package bab07;

import java.util.Scanner;

/**
 * Praktik Terbimbing 7.1: Struktur Kontrol Perulangan Dasar
 * Mendemonstrasikan for, while dengan nilai sentinel, do-while untuk validasi,
 * serta pengendalian alur break dan continue.
 */
public class Praktik07_PerulanganDasar {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("====================================================");
        System.out.println("   PRAKTIK 7.1: PERULANGAN FOR, WHILE, DO-WHILE");
        System.out.println("====================================================");

        // BAGIAN 1: Perulangan for (jumlah iterasi diketahui pasti)
        System.out.print("\n[1] Masukkan jumlah suku deret kelipatan 3 (N): ");
        int n = input.nextInt();

        int totalDeret = 0;
        System.out.print("Deret kelipatan 3: ");
        for (int i = 1; i <= n; i++) {
            int suku = i * 3;
            totalDeret += suku;
            System.out.print(suku);
            if (i < n) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println("Total akumulasi deret = " + totalDeret);

        // BAGIAN 2: Perulangan while berbasis nilai sentinel (-1 untuk berhenti)
        System.out.println("\n[2] Hitung Rata-Rata Pengeluaran Harian (ketik -1 untuk selesai)");
        double totalPengeluaran = 0.0;
        int jumlahHari = 0;

        System.out.print("Masukkan pengeluaran hari ke-1 (Rp): ");
        double nominal = input.nextDouble();

        while (nominal != -1) {
            if (nominal >= 0) {
                totalPengeluaran += nominal;
                jumlahHari++;
            } else {
                System.out.println("  -> Nominal negatif selain -1 diabaikan.");
            }
            System.out.print("Masukkan pengeluaran hari ke-" + (jumlahHari + 1) + " (Rp, -1 selesai): ");
            nominal = input.nextDouble();
        }

        if (jumlahHari > 0) {
            double rataRata = totalPengeluaran / jumlahHari;
            System.out.printf("Jumlah hari tercatat : %d hari%n", jumlahHari);
            System.out.printf("Total pengeluaran    : Rp %,.2f%n", totalPengeluaran);
            System.out.printf("Rata-rata harian     : Rp %,.2f%n", rataRata);
        } else {
            System.out.println("Tidak ada data pengeluaran yang dimasukkan.");
        }

        // BAGIAN 3: Perulangan do-while untuk validasi rentang input (1..100)
        System.out.println("\n[3] Validasi Input Nilai Kuis (harus 0 - 100)");
        int nilaiKuis;
        do {
            System.out.print("Masukkan nilai kuis (0-100): ");
            nilaiKuis = input.nextInt();
            if (nilaiKuis < 0 || nilaiKuis > 100) {
                System.out.println("  -> Nilai tidak valid! Silakan ulangi.");
            }
        } while (nilaiKuis < 0 || nilaiKuis > 100);
        System.out.println("Nilai kuis diterima: " + nilaiKuis);

        // BAGIAN 4: Pengendalian alur continue dan break
        System.out.println("\n[4] Demonstrasi continue (lewati kelipatan 4) dan break (berhenti di 15)");
        System.out.print("Bilangan yang dicetak: ");
        for (int angka = 1; angka <= 20; angka++) {
            if (angka % 4 == 0) {
                continue; // Lewati iterasi saat ini jika kelipatan 4
            }
            if (angka > 15) {
                break; // Hentikan perulangan sepenuhnya setelah melewati 15
            }
            System.out.print(angka + " ");
        }
        System.out.println("\n====================================================");

        input.close();
    }
}
