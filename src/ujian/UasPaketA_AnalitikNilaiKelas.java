package ujian;

import java.util.Scanner;

/**
 * Kunci Jawaban Soal Pemrograman UAS Paket A (Cakupan Bab 8 - Bab 14).
 * Kasus: Sistem Pemeringkatan Nilai & Pencarian NIM Berbasis Method static + Array Paralel.
 */
public class UasPaketA_AnalitikNilaiKelas {

    public static String konversiHuruf(double nilai) {
        if (nilai >= 85) return "A";
        if (nilai >= 75) return "B";
        if (nilai >= 60) return "C";
        if (nilai >= 50) return "D";
        return "E";
    }

    public static void tukarParalel(String[] nim, String[] nama, double[] nilai, int a, int b) {
        String tNim = nim[a];     nim[a] = nim[b];     nim[b] = tNim;
        String tNama = nama[a];   nama[a] = nama[b];   nama[b] = tNama;
        double tNilai = nilai[a]; nilai[a] = nilai[b]; nilai[b] = tNilai;
    }

    public static void urutkanNilaiDescending(String[] nim, String[] nama, double[] nilai) {
        for (int i = 0; i < nilai.length - 1; i++) {
            int idxMaks = i;
            for (int j = i + 1; j < nilai.length; j++) {
                if (nilai[j] > nilai[idxMaks]) {
                    idxMaks = j;
                }
            }
            if (idxMaks != i) {
                tukarParalel(nim, nama, nilai, i, idxMaks);
            }
        }
    }

    public static void urutkanNimAscending(String[] nim, String[] nama, double[] nilai) {
        for (int i = 1; i < nim.length; i++) {
            String kNim = nim[i];
            String kNama = nama[i];
            double kNilai = nilai[i];
            int j = i - 1;
            while (j >= 0 && nim[j].compareTo(kNim) > 0) {
                nim[j + 1] = nim[j];
                nama[j + 1] = nama[j];
                nilai[j + 1] = nilai[j];
                j--;
            }
            nim[j + 1] = kNim;
            nama[j + 1] = kNama;
            nilai[j + 1] = kNilai;
        }
    }

    public static int binarySearchNim(String[] nim, String target) {
        int low = 0;
        int high = nim.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = nim[mid].compareTo(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void cetakTabel(String[] nim, String[] nama, double[] nilai) {
        System.out.printf("%-4s %-12s %-18s %8s %6s%n", "No", "NIM", "Nama", "Nilai", "Huruf");
        System.out.println("-".repeat(52));
        for (int i = 0; i < nim.length; i++) {
            System.out.printf("%-4d %-12s %-18s %8.2f %6s%n",
                    (i + 1), nim[i], nama[i], nilai[i], konversiHuruf(nilai[i]));
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Jumlah mahasiswa: ");
        int n = Integer.parseInt(input.nextLine().trim());

        String[] nim = new String[n];
        String[] nama = new String[n];
        double[] nilai = new double[n];
        double total = 0.0;

        for (int i = 0; i < n; i++) {
            System.out.printf("Data ke-%d (NIM,Nama,Nilai): ", i + 1);
            String[] bagian = input.nextLine().split(",", -1);
            nim[i] = bagian[0].trim();
            nama[i] = bagian[1].trim();
            nilai[i] = Double.parseDouble(bagian[2].trim());
            total += nilai[i];
        }

        urutkanNilaiDescending(nim, nama, nilai);
        System.out.println("\n=== PERINGKAT NILAI KELAS (DESCENDING) ===");
        cetakTabel(nim, nama, nilai);
        System.out.printf("Rata-rata Kelas: %.2f%n", total / n);

        System.out.print("\nMasukkan NIM yang dicari: ");
        String cari = input.nextLine().trim();
        urutkanNimAscending(nim, nama, nilai);
        int idx = binarySearchNim(nim, cari);
        if (idx >= 0) {
            System.out.printf("DITEMUKAN -> %s | %s | Nilai: %.2f (%s)%n",
                    nim[idx], nama[idx], nilai[idx], konversiHuruf(nilai[idx]));
        } else {
            System.out.println("NIM " + cari + " tidak ditemukan.");
        }
        input.close();
    }
}
