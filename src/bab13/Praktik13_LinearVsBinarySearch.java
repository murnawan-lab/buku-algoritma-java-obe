package bab13;

import java.util.Scanner;

/**
 * Praktik Terbimbing Bab 13: Perbandingan Linear Search vs Binary Search
 * Mengimplementasikan linearSearch() dan binarySearch() melalui method static
 * serta membandingkan jumlah langkah perbandingan pada array kecil dan 10.000 elemen.
 */
public class Praktik13_LinearVsBinarySearch {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=========================================================");
        System.out.println("   PERBANDINGAN EMPIRIS LINEAR SEARCH VS BINARY SEARCH");
        System.out.println("=========================================================");

        // Bagian 1: Uji pada array kecil terurut (10 elemen)
        int[] dataKecil = {12, 19, 25, 34, 42, 56, 68, 73, 85, 94};
        System.out.print("Data kecil terurut: ");
        cetakArray(dataKecil);

        System.out.print("Masukkan nilai target yang dicari pada array kecil: ");
        int targetKecil = input.nextInt();

        int[] langkahLinear = new int[1];
        int[] langkahBinary = new int[1];

        int idxLinear = linearSearch(dataKecil, targetKecil, langkahLinear);
        System.out.println("\n--- Jejak Langkah Binary Search ---");
        int idxBinary = binarySearch(dataKecil, targetKecil, langkahBinary, true);

        System.out.println("\nHasil Pencarian pada Array Kecil (N = " + dataKecil.length + "):");
        System.out.println("  Linear Search -> Indeks: " + idxLinear
                + " | Jumlah perbandingan: " + langkahLinear[0]);
        System.out.println("  Binary Search -> Indeks: " + idxBinary
                + " | Jumlah perbandingan: " + langkahBinary[0]);

        // Bagian 2: Uji Empiris pada 10.000 Elemen Terurut
        final int UKURAN_BESAR = 10000;
        int[] dataBesar = buatArrayTerurut(UKURAN_BESAR);
        int[] daftarTargetUji = {50, 50000, 99950, 99999};
        String[] deskripsiUji = {
            "Awal array (indeks 4)",
            "Tengah array (indeks 4999)",
            "Mendekati akhir (indeks 9994)",
            "Tidak ditemukan (kasus terburuk)"
        };

        System.out.println("\n=========================================================");
        System.out.println("  UJI EMPIRIS PADA ARRAY TERURUT (N = 10.000 ELEMEN)");
        System.out.println("=========================================================");
        System.out.printf("%-34s | %8s | %8s | %7s%n",
                "Skenario Uji", "Linear", "Binary", "Indeks");
        System.out.println("---------------------------------------------------------");

        for (int i = 0; i < daftarTargetUji.length; i++) {
            int t = daftarTargetUji[i];
            int[] stepLin = new int[1];
            int[] stepBin = new int[1];

            int hasilLin = linearSearch(dataBesar, t, stepLin);
            int hasilBin = binarySearch(dataBesar, t, stepBin, false);

            // Memastikan kedua algoritma konsisten mengembalikan indeks yang sama
            int indeks = (hasilLin == hasilBin) ? hasilBin : -999;
            System.out.printf("%-34s | %8d | %8d | %7d%n",
                    deskripsiUji[i], stepLin[0], stepBin[0], indeks);
        }
        System.out.println("=========================================================");
        System.out.println("Catatan: Pada N=10.000, Binary Search maksimal ~14 langkah (log2 10.000).");

        input.close();
    }

    /**
     * Linear Search: memeriksa elemen satu per satu dari indeks 0 sampai N-1.
     * Parameter langkah[0] menyimpan jumlah perbandingan yang dilakukan.
     */
    public static int linearSearch(int[] data, int target, int[] langkah) {
        langkah[0] = 0;
        for (int i = 0; i < data.length; i++) {
            langkah[0]++;
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Binary Search: hanya valid pada array yang sudah terurut menaik.
     * Menggunakan rumus mid = low + (high - low) / 2 untuk mencegah integer overflow.
     */
    public static int binarySearch(int[] data, int target, int[] langkah, boolean tampilkanJejak) {
        langkah[0] = 0;
        int low = 0;
        int high = data.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            langkah[0]++;

            if (tampilkanJejak) {
                System.out.printf("  Langkah %d: low=%d, mid=%d (nilai=%d), high=%d%n",
                        langkah[0], low, mid, data[mid], high);
            }

            if (data[mid] == target) {
                return mid;
            } else if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static int[] buatArrayTerurut(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (i + 1) * 10; // 10, 20, 30, ..., 100000
        }
        return arr;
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
