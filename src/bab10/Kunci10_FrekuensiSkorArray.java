package bab10;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 10:
 * Analisis Data Sensor Suhu Harian (7 Hari) & Distribusi Frekuensi Kategori Suhu
 * menggunakan Array Satu Dimensi dan Array Paralel.
 */
public class Kunci10_FrekuensiSkorArray {

    public static double hitungRataRata(double[] data) {
        double total = 0.0;
        for (double v : data) {
            total += v;
        }
        return total / data.length;
    }

    public static int cariIndeksMaks(double[] data) {
        int idx = 0;
        for (int i = 1; i < data.length; i++) {
            if (data[i] > data[idx]) {
                idx = i;
            }
        }
        return idx;
    }

    public static int cariIndeksMin(double[] data) {
        int idx = 0;
        for (int i = 1; i < data.length; i++) {
            if (data[i] < data[idx]) {
                idx = i;
            }
        }
        return idx;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu"};
        double[] suhuHarian = new double[namaHari.length];

        System.out.println("========================================================");
        System.out.println("   ANALISIS DATA SENSOR SUHU HARIAN & FREKUENSI ARRAY");
        System.out.println("========================================================");

        // Pengisian array suhu untuk 7 hari
        for (int i = 0; i < namaHari.length; i++) {
            System.out.printf("Masukkan suhu hari %-6s (C): ", namaHari[i]);
            suhuHarian[i] = input.nextDouble();
        }

        double rataSuhu = hitungRataRata(suhuHarian);
        int idxTerpanas = cariIndeksMaks(suhuHarian);
        int idxTersejuk = cariIndeksMin(suhuHarian);

        // Klasifikasi ke dalam 3 kategori frekuensi: [0] Sejuk (<25), [1] Normal (25-30), [2] Panas (>30)
        int[] frekuensiKategori = new int[3];
        String[] labelKategori = {"Sejuk  (< 25.0 C)  ", "Normal (25-30.0 C) ", "Panas  (> 30.0 C)  "};

        System.out.println("\n--- Rekapitulasi Harian & Deviasi Terhadap Rata-Rata ---");
        System.out.printf("%-8s | %8s | %10s | %s%n", "Hari", "Suhu (C)", "Selisih", "Kategori");
        System.out.println("---------+----------+------------+----------");

        for (int i = 0; i < namaHari.length; i++) {
            double suhu = suhuHarian[i];
            double deviasi = suhu - rataSuhu;
            String kategori;

            if (suhu < 25.0) {
                kategori = "Sejuk";
                frekuensiKategori[0]++;
            } else if (suhu <= 30.0) {
                kategori = "Normal";
                frekuensiKategori[1]++;
            } else {
                kategori = "Panas";
                frekuensiKategori[2]++;
            }

            System.out.printf("%-8s | %8.1f | %+10.2f | %s%n",
                    namaHari[i], suhu, deviasi, kategori);
        }

        System.out.println("\n--- Ringkasan Statistik Mingguan ---");
        System.out.printf("Rata-Rata Suhu  : %.2f C%n", rataSuhu);
        System.out.printf("Hari Terpanas   : %s (%.1f C)%n", namaHari[idxTerpanas], suhuHarian[idxTerpanas]);
        System.out.printf("Hari Tersejuk   : %s (%.1f C)%n", namaHari[idxTersejuk], suhuHarian[idxTersejuk]);

        System.out.println("\n--- Diagram Batang Frekuensi Kategori ---");
        for (int k = 0; k < frekuensiKategori.length; k++) {
            System.out.printf("%s | %d hari | ", labelKategori[k], frekuensiKategori[k]);
            for (int b = 0; b < frekuensiKategori[k]; b++) {
                System.out.print("#### ");
            }
            System.out.println();
        }
        System.out.println("========================================================");

        input.close();
    }
}
