package bab08;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 8:
 * Piramida Angka Simetris dan Simulasi Tabel Jadwal Penggunaan Ruang Laboratorium.
 */
public class Kunci08_PiramidaDanSimulasiJadwal {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("========================================================");
        System.out.println("   PIRAMIDA ANGKA SIMETRIS & SIMULASI JADWAL LAB");
        System.out.println("========================================================");

        // Bagian 1: Piramida Angka Simetris (Palindrom)
        int tinggi;
        do {
            System.out.print("Masukkan tinggi piramida angka (1 - 9): ");
            tinggi = input.nextInt();
            if (tinggi < 1 || tinggi > 9) {
                System.out.println("-> Tinggi harus antara 1 sampai 9.");
            }
        } while (tinggi < 1 || tinggi > 9);

        System.out.println("\n[1] Piramida Angka Simetris (Tinggi = " + tinggi + "):");
        for (int i = 1; i <= tinggi; i++) {
            // Spasi pembentuk piramida
            for (int spasi = 1; spasi <= tinggi - i; spasi++) {
                System.out.print("  ");
            }
            // Angka menaik: 1 .. i
            for (int naik = 1; naik <= i; naik++) {
                System.out.print(naik + " ");
            }
            // Angka menurun: (i-1) .. 1
            for (int turun = i - 1; turun >= 1; turun--) {
                System.out.print(turun + " ");
            }
            System.out.println();
        }

        // Bagian 2: Simulasi Tabel Jadwal Ruang Lab (Hari x Sesi)
        System.out.print("\n[2] Masukkan jumlah hari operasional (1 - 5): ");
        int jumlahHari = input.nextInt();
        System.out.print("    Masukkan jumlah sesi per hari (1 - 6): ");
        int jumlahSesi = input.nextInt();

        int sesiPraktikum = 0;
        int sesiPerawatan = 0;
        int sesiKosong = 0;

        System.out.println("\nPeta Jadwal Laboratorium Komputer:");
        System.out.print("Hari   |");
        for (int s = 1; s <= jumlahSesi; s++) {
            System.out.printf(" Sesi-%d |", s);
        }
        System.out.println();

        System.out.print("-------+");
        for (int s = 1; s <= jumlahSesi; s++) {
            System.out.print("--------+");
        }
        System.out.println();

        for (int h = 1; h <= jumlahHari; h++) {
            System.out.printf("Hari %d |", h);
            for (int s = 1; s <= jumlahSesi; s++) {
                String status;
                if (h == jumlahHari && s == jumlahSesi) {
                    status = "MAINT";
                    sesiPerawatan++;
                } else if ((h + s) % 2 == 0) {
                    status = "PRAK";
                    sesiPraktikum++;
                } else {
                    status = "FREE";
                    sesiKosong++;
                }
                System.out.printf(" %-6s |", status);
            }
            System.out.println();
        }

        System.out.println("\nRingkasan Alokasi Sesi:");
        System.out.printf("  Praktikum (PRAK) : %d sesi%n", sesiPraktikum);
        System.out.printf("  Tersedia  (FREE) : %d sesi%n", sesiKosong);
        System.out.printf("  Perawatan (MAINT): %d sesi%n", sesiPerawatan);
        System.out.println("========================================================");

        input.close();
    }
}
