package bab14;

import java.util.Scanner;

/**
 * Praktik Terbimbing Bab 14: Perbandingan Bubble Sort, Selection Sort, dan Insertion Sort
 * Menampilkan jejak pass-by-pass pada array kecil serta benchmarking empiris
 * jumlah perbandingan, pertukaran/pergeseran, dan waktu eksekusi pada 1.000 elemen acak.
 */
public class Praktik14_PerbandinganTigaSorting {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===================================================================");
        System.out.println("   PERBANDINGAN BUBBLE SORT, SELECTION SORT, DAN INSERTION SORT");
        System.out.println("===================================================================");

        // Bagian 1: Jejak pass-by-pass pada array kecil dari input pengguna
        System.out.print("Masukkan jumlah elemen array kecil (disarankan 5-8): ");
        int n = input.nextInt();
        int[] dataAwal = new int[n];

        System.out.println("Masukkan " + n + " bilangan bulat:");
        for (int i = 0; i < n; i++) {
            System.out.print("  Elemen[" + i + "]: ");
            dataAwal[i] = input.nextInt();
        }

        System.out.print("\nArray awal: ");
        cetakArray(dataAwal);

        // Uji Bubble Sort pada salinan array
        int[] salinBubble = salinArray(dataAwal);
        long[] metrikBubble = new long[2];
        System.out.println("\n--- Jejak Bubble Sort ---");
        bubbleSort(salinBubble, metrikBubble, true);
        System.out.println("Ringkasan Bubble Sort    -> Perbandingan: " + metrikBubble[0]
                + ", Pertukaran (swap): " + metrikBubble[1]);

        // Uji Selection Sort pada salinan array
        int[] salinSelection = salinArray(dataAwal);
        long[] metrikSelection = new long[2];
        System.out.println("\n--- Jejak Selection Sort ---");
        selectionSort(salinSelection, metrikSelection, true);
        System.out.println("Ringkasan Selection Sort -> Perbandingan: " + metrikSelection[0]
                + ", Pertukaran (swap): " + metrikSelection[1]);

        // Uji Insertion Sort pada salinan array
        int[] salinInsertion = salinArray(dataAwal);
        long[] metrikInsertion = new long[2];
        System.out.println("\n--- Jejak Insertion Sort ---");
        insertionSort(salinInsertion, metrikInsertion, true);
        System.out.println("Ringkasan Insertion Sort -> Perbandingan: " + metrikInsertion[0]
                + ", Pergeseran (shift): " + metrikInsertion[1]);

        // Bagian 2: Benchmarking empiris pada 1.000 elemen acak deterministik
        final int UKURAN_BENCHMARK = 1000;
        final long SEED_TETAP = 202604L;
        int[] dataBenchmark = buatDataAcakDeterministik(UKURAN_BENCHMARK, SEED_TETAP);

        int[] b1 = salinArray(dataBenchmark);
        int[] b2 = salinArray(dataBenchmark);
        int[] b3 = salinArray(dataBenchmark);

        long[] m1 = new long[2];
        long[] m2 = new long[2];
        long[] m3 = new long[2];

        long t0 = System.nanoTime();
        bubbleSort(b1, m1, false);
        double durasiBubbleMs = (System.nanoTime() - t0) / 1_000_000.0;

        t0 = System.nanoTime();
        selectionSort(b2, m2, false);
        double durasiSelectionMs = (System.nanoTime() - t0) / 1_000_000.0;

        t0 = System.nanoTime();
        insertionSort(b3, m3, false);
        double durasiInsertionMs = (System.nanoTime() - t0) / 1_000_000.0;

        System.out.println("\n===================================================================");
        System.out.println("  BENCHMARK EMPIRIS: 1.000 ELEMEN ACAK (SEED = " + SEED_TETAP + ")");
        System.out.println("===================================================================");
        System.out.printf("%-16s | %13s | %14s | %9s | %7s%n",
                "Algoritma", "Perbandingan", "Swap / Shift", "Durasi ms", "Terurut");
        System.out.println("-------------------------------------------------------------------");
        System.out.printf("%-16s | %,13d | %,14d | %9.3f | %-7s%n",
                "Bubble Sort", m1[0], m1[1], durasiBubbleMs, cekTerurut(b1) ? "YA" : "TIDAK");
        System.out.printf("%-16s | %,13d | %,14d | %9.3f | %-7s%n",
                "Selection Sort", m2[0], m2[1], durasiSelectionMs, cekTerurut(b2) ? "YA" : "TIDAK");
        System.out.printf("%-16s | %,13d | %,14d | %9.3f | %-7s%n",
                "Insertion Sort", m3[0], m3[1], durasiInsertionMs, cekTerurut(b3) ? "YA" : "TIDAK");
        System.out.println("===================================================================");

        input.close();
    }

    /**
     * Bubble Sort menaik dengan optimasi flag tertukar (early exit).
     * metrik[0] = jumlah perbandingan, metrik[1] = jumlah swap.
     */
    public static void bubbleSort(int[] arr, long[] metrik, boolean tampilkanJejak) {
        metrik[0] = 0;
        metrik[1] = 0;
        int n = arr.length;

        for (int pass = 0; pass < n - 1; pass++) {
            boolean adaPertukaran = false;
            for (int j = 0; j < n - 1 - pass; j++) {
                metrik[0]++;
                if (arr[j] > arr[j + 1]) {
                    int sementara = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = sementara;
                    metrik[1]++;
                    adaPertukaran = true;
                }
            }
            if (tampilkanJejak) {
                System.out.print("  Pass " + (pass + 1) + ": ");
                cetakArray(arr);
            }
            if (!adaPertukaran) {
                break;
            }
        }
    }

    /**
     * Selection Sort menaik: mencari elemen terkecil tiap pass lalu menukarnya sekali.
     * metrik[0] = jumlah perbandingan, metrik[1] = jumlah swap.
     */
    public static void selectionSort(int[] arr, long[] metrik, boolean tampilkanJejak) {
        metrik[0] = 0;
        metrik[1] = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int idxMin = i;
            for (int j = i + 1; j < n; j++) {
                metrik[0]++;
                if (arr[j] < arr[idxMin]) {
                    idxMin = j;
                }
            }
            if (idxMin != i) {
                int sementara = arr[i];
                arr[i] = arr[idxMin];
                arr[idxMin] = sementara;
                metrik[1]++;
            }
            if (tampilkanJejak) {
                System.out.print("  Pass " + (i + 1) + ": ");
                cetakArray(arr);
            }
        }
    }

    /**
     * Insertion Sort menaik: menyisipkan kunci (key) ke bagian kiri yang sudah terurut.
     * metrik[0] = jumlah perbandingan, metrik[1] = jumlah pergeseran (shift).
     */
    public static void insertionSort(int[] arr, long[] metrik, boolean tampilkanJejak) {
        metrik[0] = 0;
        metrik[1] = 0;
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int kunci = arr[i];
            int j = i - 1;

            while (j >= 0) {
                metrik[0]++;
                if (arr[j] > kunci) {
                    arr[j + 1] = arr[j];
                    metrik[1]++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = kunci;

            if (tampilkanJejak) {
                System.out.print("  Pass " + i + ": ");
                cetakArray(arr);
            }
        }
    }

    /**
     * Membangkitkan data acak deterministik menggunakan Linear Congruential Generator (LCG).
     */
    public static int[] buatDataAcakDeterministik(int n, long seed) {
        int[] data = new int[n];
        long nilai = seed;
        for (int i = 0; i < n; i++) {
            nilai = (nilai * 1103515245L + 12345L) & 0x7fffffffL;
            data[i] = (int) (nilai % 10000);
        }
        return data;
    }

    public static int[] salinArray(int[] sumber) {
        int[] salinan = new int[sumber.length];
        for (int i = 0; i < sumber.length; i++) {
            salinan[i] = sumber[i];
        }
        return salinan;
    }

    public static boolean cekTerurut(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static void cetakArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
