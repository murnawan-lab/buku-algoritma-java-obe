package bab13;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 13:
 * Sistem Pencarian Data Mahasiswa pada Array Paralel
 * Menggunakan Binary Search untuk NIM terurut dan Linear Search untuk pencarian nama parsial.
 */
public class Kunci13_PencarianDataMahasiswa {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array paralel terurut menaik berdasarkan NIM
        String[] daftarNim = {
            "2025010011", "2025010014", "2025010019", "2025010023",
            "2025010028", "2025010035", "2025010041", "2025010049"
        };
        String[] daftarNama = {
            "Alya Ramadhani", "Bagas Pratama", "Citra Lestari", "Dimas Saputra",
            "Eka Putri Wijaya", "Fajar Nugroho", "Gita Permata", "Hendra Pratama"
        };
        double[] daftarIpk = {3.85, 3.42, 3.91, 3.15, 3.68, 3.27, 3.74, 3.50};

        System.out.println("=========================================================");
        System.out.println("     PENCARIAN DATA MAHASISWA (BINARY & LINEAR SEARCH)");
        System.out.println("=========================================================");

        // 1. Pencarian NIM tepat dengan Binary Search
        System.out.print("Masukkan NIM yang dicari (contoh 2025010035): ");
        String targetNim = input.nextLine().trim();

        int[] langkah = new int[1];
        int posisi = binarySearchNim(daftarNim, targetNim, langkah);
        if (posisi != -1) {
            System.out.println("Hasil Binary Search (ditemukan dalam " + langkah[0] + " perbandingan):");
            System.out.printf("  NIM: %s | Nama: %s | IPK: %.2f%n",
                    daftarNim[posisi], daftarNama[posisi], daftarIpk[posisi]);
        } else {
            System.out.println("NIM '" + targetNim + "' tidak ditemukan ("
                    + langkah[0] + " perbandingan).");
        }

        // 2. Pencarian nama parsial dengan Linear Search
        System.out.print("\nMasukkan kata kunci nama mahasiswa (contoh: Pratama): ");
        String kunciNama = input.nextLine().trim();

        int ditemukan = linearSearchNama(daftarNim, daftarNama, daftarIpk, kunciNama);
        if (ditemukan == 0) {
            System.out.println("Tidak ada mahasiswa dengan nama mengandung \"" + kunciNama + "\".");
        } else {
            System.out.println("Total mahasiswa ditemukan: " + ditemukan);
        }

        input.close();
    }

    public static int binarySearchNim(String[] nim, String target, int[] langkah) {
        langkah[0] = 0;
        int low = 0;
        int high = nim.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            langkah[0]++;
            int cmp = nim[mid].compareTo(target);

            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static int linearSearchNama(String[] nim, String[] nama, double[] ipk, String kunci) {
        String kunciKecil = kunci.toLowerCase();
        int jumlah = 0;

        System.out.println("Hasil Linear Search untuk kata kunci \"" + kunci + "\":");
        for (int i = 0; i < nama.length; i++) {
            if (nama[i].toLowerCase().contains(kunciKecil)) {
                System.out.printf("  - [%s] %-20s | IPK: %.2f%n", nim[i], nama[i], ipk[i]);
                jumlah++;
            }
        }
        return jumlah;
    }
}
