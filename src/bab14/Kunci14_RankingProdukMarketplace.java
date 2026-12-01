package bab14;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 14:
 * Sistem Pemeringkatan Produk Marketplace dengan Pengurutan Array Paralel
 * Mendukung pengurutan berdasarkan rating tertinggi (Selection Sort descending)
 * atau harga termurah (Insertion Sort ascending).
 */
public class Kunci14_RankingProdukMarketplace {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] namaProduk = {
            "Earbuds Bluetooth ANC",
            "Powerbank Fast Charge 20000mAh",
            "Mouse Vertical Wireless",
            "Keyboard Compact 65%",
            "Lampu Meja LED USB",
            "Tas Laptop Anti Air 15 Inci"
        };
        double[] rating = {4.7, 4.9, 4.5, 4.8, 4.6, 4.9};
        int[] terjual = {420, 860, 215, 530, 610, 390};
        int[] harga = {349000, 289000, 215000, 520000, 125000, 245000};

        System.out.println("===================================================================");
        System.out.println("          SISTEM PEMERINGKATAN PRODUK MARKETPLACE");
        System.out.println("===================================================================");
        System.out.println("Pilih mode pengurutan:");
        System.out.println("  1. Rating Tertinggi -> Terendah (tie-breaker: jumlah terjual)");
        System.out.println("  2. Harga Termurah -> Termahal");
        System.out.print("Masukkan pilihan (1/2): ");
        int mode = input.nextInt();

        if (mode == 1) {
            urutkanRatingTerbaik(namaProduk, rating, terjual, harga);
            cetakTabelProduk(namaProduk, rating, terjual, harga,
                    "PERINGKAT PRODUK BERDASARKAN RATING TERTINGGI");
        } else if (mode == 2) {
            urutkanHargaTermurah(namaProduk, rating, terjual, harga);
            cetakTabelProduk(namaProduk, rating, terjual, harga,
                    "PERINGKAT PRODUK BERDASARKAN HARGA TERMURAH");
        } else {
            System.out.println("Pilihan mode tidak valid.");
        }

        input.close();
    }

    /**
     * Selection Sort descending berdasarkan rating; jika rating sama,
     * produk dengan jumlah terjual lebih banyak diletakkan lebih dulu.
     */
    public static void urutkanRatingTerbaik(
            String[] nama, double[] rating, int[] terjual, int[] harga) {
        int n = nama.length;
        for (int i = 0; i < n - 1; i++) {
            int idxTerbaik = i;
            for (int j = i + 1; j < n; j++) {
                boolean lebihBaik = (rating[j] > rating[idxTerbaik])
                        || (rating[j] == rating[idxTerbaik] && terjual[j] > terjual[idxTerbaik]);
                if (lebihBaik) {
                    idxTerbaik = j;
                }
            }
            if (idxTerbaik != i) {
                tukar(nama, rating, terjual, harga, i, idxTerbaik);
            }
        }
    }

    /**
     * Insertion Sort ascending berdasarkan harga, menjaga sinkronisasi 4 array paralel.
     */
    public static void urutkanHargaTermurah(
            String[] nama, double[] rating, int[] terjual, int[] harga) {
        int n = nama.length;
        for (int i = 1; i < n; i++) {
            String kunciNama = nama[i];
            double kunciRating = rating[i];
            int kunciTerjual = terjual[i];
            int kunciHarga = harga[i];

            int j = i - 1;
            while (j >= 0 && harga[j] > kunciHarga) {
                nama[j + 1] = nama[j];
                rating[j + 1] = rating[j];
                terjual[j + 1] = terjual[j];
                harga[j + 1] = harga[j];
                j--;
            }

            nama[j + 1] = kunciNama;
            rating[j + 1] = kunciRating;
            terjual[j + 1] = kunciTerjual;
            harga[j + 1] = kunciHarga;
        }
    }

    public static void tukar(
            String[] nama, double[] rating, int[] terjual, int[] harga, int a, int b) {
        String tNama = nama[a];
        nama[a] = nama[b];
        nama[b] = tNama;

        double tRating = rating[a];
        rating[a] = rating[b];
        rating[b] = tRating;

        int tTerjual = terjual[a];
        terjual[a] = terjual[b];
        terjual[b] = tTerjual;

        int tHarga = harga[a];
        harga[a] = harga[b];
        harga[b] = tHarga;
    }

    public static void cetakTabelProduk(
            String[] nama, double[] rating, int[] terjual, int[] harga, String judul) {
        System.out.println("\n" + judul);
        System.out.println("+----+--------------------------------+--------+---------+--------------+");
        System.out.printf("| %-2s | %-30s | %6s | %7s | %12s |%n",
                "Rk", "NAMA PRODUK", "RATING", "TERJUAL", "HARGA (Rp)");
        System.out.println("+----+--------------------------------+--------+---------+--------------+");
        for (int i = 0; i < nama.length; i++) {
            System.out.printf("| %2d | %-30s | %6.1f | %7d | %,12d |%n",
                    (i + 1), nama[i], rating[i], terjual[i], harga[i]);
        }
        System.out.println("+----+--------------------------------+--------+---------+--------------+");
    }
}
