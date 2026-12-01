package ujian;

import java.util.Scanner;

/**
 * Kunci Jawaban Soal Pemrograman UAS Paket B (Cakupan Bab 8 - Bab 14).
 * Kasus: Sistem Rekap Stok Gudang 2D, Pengurutan Harga, & Pencarian Produk CSV.
 */
public class UasPaketB_GudangProdukCSV {

    public static int hitungTotalStokBaris(int[] barisStok) {
        int sum = 0;
        for (int v : barisStok) {
            sum += v;
        }
        return sum;
    }

    public static void urutkanHargaAscending(String[] kode, String[] nama, double[] harga, int[][] stok) {
        for (int i = 0; i < harga.length - 1; i++) {
            boolean adaTukar = false;
            for (int j = 0; j < harga.length - 1 - i; j++) {
                if (harga[j] > harga[j + 1]) {
                    String tk = kode[j]; kode[j] = kode[j + 1]; kode[j + 1] = tk;
                    String tn = nama[j]; nama[j] = nama[j + 1]; nama[j + 1] = tn;
                    double th = harga[j]; harga[j] = harga[j + 1]; harga[j + 1] = th;
                    int[] ts = stok[j]; stok[j] = stok[j + 1]; stok[j + 1] = ts;
                    adaTukar = true;
                }
            }
            if (!adaTukar) break;
        }
    }

    public static void cariKataKunci(String[] kode, String[] nama, double[] harga, int[][] stok, String kunci) {
        boolean ketemu = false;
        String k = kunci.toLowerCase();
        for (int i = 0; i < nama.length; i++) {
            if (nama[i].toLowerCase().contains(k)) {
                System.out.printf("  -> %-8s | %-18s | Rp%,10.0f | Total Stok: %d%n",
                        kode[i], nama[i], harga[i], hitungTotalStokBaris(stok[i]));
                ketemu = true;
            }
        }
        if (!ketemu) {
            System.out.println("  Produk dengan kata kunci '" + kunci + "' tidak ditemukan.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Jumlah produk: ");
        int n = Integer.parseInt(input.nextLine().trim());

        String[] kode = new String[n];
        String[] nama = new String[n];
        double[] harga = new double[n];
        int[][] stok = new int[n][3]; // 3 cabang gudang: G1, G2, G3

        for (int i = 0; i < n; i++) {
            System.out.printf("CSV Produk-%d (Kode,Nama,Harga,G1,G2,G3): ", i + 1);
            String[] col = input.nextLine().split(",", -1);
            kode[i] = col[0].trim();
            nama[i] = col[1].trim();
            harga[i] = Double.parseDouble(col[2].trim());
            stok[i][0] = Integer.parseInt(col[3].trim());
            stok[i][1] = Integer.parseInt(col[4].trim());
            stok[i][2] = Integer.parseInt(col[5].trim());
        }

        urutkanHargaAscending(kode, nama, harga, stok);
        System.out.println("\n=== KATALOG PRODUK TERURUT HARGA TERMURAH ===");
        System.out.printf("%-8s %-18s %12s %5s %5s %5s %7s%n",
                "Kode", "Nama Produk", "Harga", "G1", "G2", "G3", "Total");
        System.out.println("=".repeat(66));
        for (int i = 0; i < n; i++) {
            System.out.printf("%-8s %-18s %,12.0f %5d %5d %5d %7d%n",
                    kode[i], nama[i], harga[i], stok[i][0], stok[i][1], stok[i][2],
                    hitungTotalStokBaris(stok[i]));
        }

        System.out.print("\nCari produk berdasarkan kata kunci nama: ");
        String kunci = input.nextLine().trim();
        System.out.println("Hasil Pencarian Linear:");
        cariKataKunci(kode, nama, harga, stok, kunci);
        input.close();
    }
}
