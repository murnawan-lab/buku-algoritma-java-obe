package bab11;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 11:
 * Sistem Pemesanan Kursi Bioskop Mini (4 Baris x 5 Kolom)
 * Menggunakan array 2D char[][] dan method static secara prosedural.
 */
public class Kunci11_BookingKursiBioskop {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int BARIS = 4;
        final int KOLOM = 5;
        final int HARGA_TIKET = 45000;

        char[][] kursi = inisialisasiKursi(BARIS, KOLOM);
        int pilihan;

        System.out.println("==========================================");
        System.out.println("    SISTEM BOOKING KURSI BIOSKOP MINI");
        System.out.println("==========================================");

        do {
            System.out.println("\nMenu Layanan:");
            System.out.println("1. Lihat Denah Kursi");
            System.out.println("2. Pesan Kursi");
            System.out.println("3. Laporan Okupansi & Pendapatan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-3): ");
            pilihan = input.nextInt();

            if (pilihan == 1) {
                cetakDenah(kursi);
            } else if (pilihan == 2) {
                cetakDenah(kursi);
                System.out.print("Masukkan nomor baris (1-" + BARIS + "): ");
                int b = input.nextInt() - 1;
                System.out.print("Masukkan nomor kolom (1-" + KOLOM + "): ");
                int k = input.nextInt() - 1;
                pesanKursi(kursi, b, k);
            } else if (pilihan == 3) {
                cetakStatistik(kursi, HARGA_TIKET);
            } else if (pilihan == 0) {
                System.out.println("Terima kasih telah menggunakan layanan bioskop.");
            } else {
                System.out.println("Pilihan menu tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }

    public static char[][] inisialisasiKursi(int baris, int kolom) {
        char[][] denah = new char[baris][kolom];
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                denah[i][j] = 'O';
            }
        }
        return denah;
    }

    public static void cetakDenah(char[][] kursi) {
        System.out.println("\n        [ LAYAR BIOSKOP ]");
        System.out.print("     ");
        for (int j = 0; j < kursi[0].length; j++) {
            System.out.printf(" %d  ", (j + 1));
        }
        System.out.println();

        for (int i = 0; i < kursi.length; i++) {
            char labelBaris = (char) ('A' + i);
            System.out.printf(" %c | ", labelBaris);
            for (int j = 0; j < kursi[i].length; j++) {
                System.out.printf("[%c] ", kursi[i][j]);
            }
            System.out.println();
        }
        System.out.println("Keterangan: [O] Kosong, [X] Sudah Dipesan");
    }

    public static void pesanKursi(char[][] kursi, int b, int k) {
        if (b < 0 || b >= kursi.length || k < 0 || k >= kursi[0].length) {
            System.out.println("Gagal: Nomor baris atau kolom tidak valid.");
            return;
        }
        if (kursi[b][k] == 'X') {
            System.out.println("Gagal: Kursi " + (char) ('A' + b) + (k + 1) + " sudah terisi.");
            return;
        }
        kursi[b][k] = 'X';
        System.out.println("Berhasil: Kursi " + (char) ('A' + b) + (k + 1) + " telah dipesan.");
    }

    public static void cetakStatistik(char[][] kursi, int hargaTiket) {
        int totalKursi = kursi.length * kursi[0].length;
        int terisi = 0;

        for (int i = 0; i < kursi.length; i++) {
            for (int j = 0; j < kursi[i].length; j++) {
                if (kursi[i][j] == 'X') {
                    terisi++;
                }
            }
        }

        int kosong = totalKursi - terisi;
        double okupansi = (terisi * 100.0) / totalKursi;
        long pendapatan = (long) terisi * hargaTiket;

        System.out.println("\n--- LAPORAN OKUPANSI STUDIO ---");
        System.out.println("Total Kursi    : " + totalKursi);
        System.out.println("Kursi Terisi   : " + terisi);
        System.out.println("Kursi Tersedia : " + kosong);
        System.out.printf("Tingkat Hunian : %.1f%%%n", okupansi);
        System.out.printf("Total Penjualan: Rp %,d%n", pendapatan);
    }
}
