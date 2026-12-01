package bab13;

import java.util.Scanner;

/**
 * Studi Kasus Terapan Bab 13:
 * Sistem Pencarian Katalog Produk / SKU Marketplace
 * Menggabungkan Binary Search untuk pencarian kode SKU terurut dan
 * Linear Search parsial untuk pencarian kata kunci nama produk pada array paralel.
 */
public class Kasus13_PencarianKatalogSKU {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array paralel katalog produk (wajib terurut menaik berdasarkan kodeSku)
        String[] kodeSku = {
            "SKU-101", "SKU-102", "SKU-103", "SKU-104", "SKU-105",
            "SKU-106", "SKU-107", "SKU-108", "SKU-109", "SKU-110"
        };
        String[] namaProduk = {
            "Keyboard Mekanikal TKL",
            "Mouse Wireless Ergonomis",
            "Headset Gaming USB",
            "Webcam Full HD 1080p",
            "Hub USB-C 7-in-1",
            "SSD Eksternal NVMe 1TB",
            "Monitor IPS 24 Inci",
            "Stand Laptop Aluminium",
            "Mousepad Deskmat XL",
            "Kabel HDMI 2.1 Braided"
        };
        String[] kategori = {
            "Input", "Input", "Audio", "Kamera", "Aksesoris",
            "Penyimpanan", "Display", "Aksesoris", "Aksesoris", "Kabel"
        };
        int[] harga = {
            485000, 195000, 320000, 410000, 275000,
            1350000, 1890000, 165000, 95000, 85000
        };
        int[] stok = {15, 28, 12, 9, 20, 7, 5, 30, 40, 25};

        int pilihan;
        System.out.println("===================================================================");
        System.out.println("         SISTEM PENCARIAN KATALOG PRODUK / SKU MARKETPLACE");
        System.out.println("===================================================================");

        do {
            System.out.println("\nMenu Katalog:");
            System.out.println("1. Tampilkan Semua Produk");
            System.out.println("2. Cari Berdasarkan Kode SKU (Binary Search)");
            System.out.println("3. Cari Berdasarkan Kata Kunci Nama (Linear Search Parsial)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-3): ");
            pilihan = input.nextInt();
            input.nextLine(); // Membersihkan buffer newline

            if (pilihan == 1) {
                tampilkanKatalog(kodeSku, namaProduk, kategori, harga, stok);
            } else if (pilihan == 2) {
                System.out.print("Masukkan Kode SKU (contoh SKU-106): ");
                String cariSku = input.nextLine().trim().toUpperCase();
                int[] langkah = new int[1];
                int idx = cariSkuBinary(kodeSku, cariSku, langkah);

                if (idx != -1) {
                    System.out.println("\n[DITEMUKAN] dalam " + langkah[0] + " perbandingan (Binary Search):");
                    cetakDetailProduk(kodeSku, namaProduk, kategori, harga, stok, idx);
                } else {
                    System.out.println("\n[TIDAK DITEMUKAN] Kode SKU '" + cariSku
                            + "' tidak ada (diperiksa dalam " + langkah[0] + " langkah).");
                }
            } else if (pilihan == 3) {
                System.out.print("Masukkan kata kunci nama produk (contoh: USB atau Mouse): ");
                String kataKunci = input.nextLine().trim();
                cariNamaLinear(kodeSku, namaProduk, kategori, harga, stok, kataKunci);
            } else if (pilihan == 0) {
                System.out.println("Terima kasih telah menggunakan Sistem Pencarian Katalog.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }

    public static void tampilkanKatalog(
            String[] sku, String[] nama, String[] kat, int[] harga, int[] stok) {
        System.out.println("\n+---------+--------------------------+-------------+--------------+------+");
        System.out.printf("| %-7s | %-24s | %-11s | %12s | %4s |%n",
                "SKU", "NAMA PRODUK", "KATEGORI", "HARGA (Rp)", "STOK");
        System.out.println("+---------+--------------------------+-------------+--------------+------+");
        for (int i = 0; i < sku.length; i++) {
            System.out.printf("| %-7s | %-24s | %-11s | %,12d | %4d |%n",
                    sku[i], nama[i], kat[i], harga[i], stok[i]);
        }
        System.out.println("+---------+--------------------------+-------------+--------------+------+");
    }

    /**
     * Binary Search untuk array String kodeSku yang terurut menaik.
     */
    public static int cariSkuBinary(String[] sku, String target, int[] langkah) {
        langkah[0] = 0;
        int low = 0;
        int high = sku.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            langkah[0]++;
            int banding = sku[mid].compareToIgnoreCase(target);

            if (banding == 0) {
                return mid;
            } else if (banding < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Linear Search parsial: menemukan seluruh produk yang namanya memuat kata kunci.
     */
    public static void cariNamaLinear(
            String[] sku, String[] nama, String[] kat, int[] harga, int[] stok, String kataKunci) {
        String kunciLower = kataKunci.toLowerCase();
        int jumlahCocok = 0;

        System.out.println("\nHasil pencarian Linear Search untuk kata kunci \"" + kataKunci + "\":");
        for (int i = 0; i < nama.length; i++) {
            if (nama[i].toLowerCase().contains(kunciLower)) {
                System.out.printf("  - [%s] %-24s | %-11s | Rp %,d | Stok: %d%n",
                        sku[i], nama[i], kat[i], harga[i], stok[i]);
                jumlahCocok++;
            }
        }

        if (jumlahCocok == 0) {
            System.out.println("  Tidak ada produk yang cocok dengan kata kunci tersebut.");
        } else {
            System.out.println("Total ditemukan: " + jumlahCocok
                    + " produk (memeriksa seluruh " + nama.length + " entri).");
        }
    }

    public static void cetakDetailProduk(
            String[] sku, String[] nama, String[] kat, int[] harga, int[] stok, int idx) {
        System.out.println("  Kode SKU    : " + sku[idx]);
        System.out.println("  Nama Produk : " + nama[idx]);
        System.out.println("  Kategori    : " + kat[idx]);
        System.out.printf("  Harga       : Rp %,d%n", harga[idx]);
        System.out.println("  Stok        : " + stok[idx] + " unit");
    }
}
