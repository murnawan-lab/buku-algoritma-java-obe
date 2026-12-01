package bab08;

import java.util.Scanner;

/**
 * Studi Kasus Terapan 8.1:
 * Generator Peta Ketersediaan Slot Parkir Multi-Lantai dan Rekapitulasi Skor
 * Multi-Peserta Multi-Babak di Konsol menggunakan Nested Loop.
 */
public class Kasus08_PetaSlotParkirDanSkor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==========================================================");
        System.out.println("   BAGIAN A: GENERATOR PETA SLOT PARKIR GEDUNG KAMPUS");
        System.out.println("==========================================================");

        System.out.print("Masukkan jumlah lantai parkir (1-5): ");
        int jumlahLantai = input.nextInt();
        System.out.print("Masukkan jumlah slot per lantai (1-10): ");
        int slotPerLantai = input.nextInt();

        int totalTersedia = 0;
        int totalTerisi = 0;
        int totalEV = 0;

        System.out.println("\nKeterangan: [O]=Tersedia, [X]=Terisi, [E]=Khusus EV");
        System.out.println("----------------------------------------------------------");

        // Outer loop: baris lantai, Inner loop: kolom nomor slot
        for (int lantai = 1; lantai <= jumlahLantai; lantai++) {
            System.out.printf("Lantai %d : ", lantai);
            for (int slot = 1; slot <= slotPerLantai; slot++) {
                // Aturan simulasi peta status berdasarkan koordinat (lantai, slot)
                if (lantai == 1 && slot <= 2) {
                    System.out.printf("L%d-%02d[E] ", lantai, slot);
                    totalEV++;
                } else if ((lantai + slot) % 3 == 0) {
                    System.out.printf("L%d-%02d[X] ", lantai, slot);
                    totalTerisi++;
                } else {
                    System.out.printf("L%d-%02d[O] ", lantai, slot);
                    totalTersedia++;
                }
            }
            System.out.println();
        }

        int totalSlot = jumlahLantai * slotPerLantai;
        System.out.println("----------------------------------------------------------");
        System.out.printf("Total Slot: %d | Tersedia: %d | Terisi: %d | Khusus EV: %d%n",
                totalSlot, totalTersedia, totalTerisi, totalEV);

        System.out.println("\n==========================================================");
        System.out.println("   BAGIAN B: REKAP SKOR MULTI-PESERTA MULTI-BABAK");
        System.out.println("==========================================================");

        System.out.print("Masukkan jumlah peserta lomba : ");
        int jumlahPeserta = input.nextInt();
        System.out.print("Masukkan jumlah babak lomba   : ");
        int jumlahBabak = input.nextInt();

        int pesertaTerbaik = 0;
        double rataRataTertinggi = -1.0;

        // Outer loop: iterasi per peserta
        for (int p = 1; p <= jumlahPeserta; p++) {
            System.out.println("\n--- Input Skor Peserta #" + p + " ---");
            double totalSkorPeserta = 0.0;
            double skorTertinggiPeserta = -1.0;

            // Inner loop: iterasi per babak untuk peserta ke-p
            for (int b = 1; b <= jumlahBabak; b++) {
                double skor;
                do {
                    System.out.print("  Skor Babak " + b + " (0-100): ");
                    skor = input.nextDouble();
                    if (skor < 0 || skor > 100) {
                        System.out.println("  -> Skor tidak valid! Harus 0 - 100.");
                    }
                } while (skor < 0 || skor > 100);

                totalSkorPeserta += skor;
                if (skor > skorTertinggiPeserta) {
                    skorTertinggiPeserta = skor;
                }
            }

            double rataRata = totalSkorPeserta / jumlahBabak;
            System.out.printf("  => Rekap Peserta #%d | Total: %.1f | Rata-rata: %.2f | Terbaik: %.1f%n",
                    p, totalSkorPeserta, rataRata, skorTertinggiPeserta);

            if (rataRata > rataRataTertinggi) {
                rataRataTertinggi = rataRata;
                pesertaTerbaik = p;
            }
        }

        System.out.println("\n==========================================================");
        System.out.printf("PERAIH SKOR RATA-RATA TERTINGGI: Peserta #%d (%.2f)%n",
                pesertaTerbaik, rataRataTertinggi);
        System.out.println("==========================================================");

        input.close();
    }
}
