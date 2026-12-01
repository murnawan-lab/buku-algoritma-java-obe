package bab12;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 12:
 * Parser dan Rekapitulasi Log Transaksi Berformat CSV
 * Format per baris: ID,NamaProduk,Kategori,Qty,HargaSatuan
 */
public class Kunci12_ParserTransaksiCSV {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===================================================================");
        System.out.println("          PARSER & REKAPITULASI LOG TRANSAKSI CSV");
        System.out.println("===================================================================");

        System.out.print("Masukkan jumlah baris transaksi CSV: ");
        int n = input.nextInt();
        input.nextLine(); // Bersihkan buffer newline

        if (n <= 0) {
            System.out.println("Tidak ada transaksi yang diproses.");
            input.close();
            return;
        }

        String[] daftarBaris = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Transaksi ke-" + (i + 1) + ": ");
            daftarBaris[i] = input.nextLine();
        }

        prosesTransaksiCsv(daftarBaris);
        input.close();
    }

    public static void prosesTransaksiCsv(String[] daftarBaris) {
        System.out.println("\n+--------+--------------------+--------------+-----+---------------+");
        System.out.printf("| %-6s | %-18s | %-12s | %3s | %13s |%n",
                "ID", "NAMA PRODUK", "KATEGORI", "QTY", "SUBTOTAL (Rp)");
        System.out.println("+--------+--------------------+--------------+-----+---------------+");

        long totalOmzet = 0;
        long subtotalTertinggi = -1;
        String produkTertinggi = "-";
        int barisValid = 0;

        for (int i = 0; i < daftarBaris.length; i++) {
            String[] bagian = daftarBaris[i].split(",");
            if (bagian.length != 5) {
                System.out.println("| [ERROR] Baris ke-" + (i + 1) + " tidak memiliki tepat 5 kolom CSV.         |");
                continue;
            }

            String id = bagian[0].trim();
            String nama = bagian[1].trim();
            String kategori = bagian[2].trim();
            String strQty = bagian[3].trim();
            String strHarga = bagian[4].trim();

            if (!adalahAngkaBulat(strQty) || !adalahAngkaBulat(strHarga)) {
                System.out.println("| [ERROR] Baris ke-" + (i + 1) + " memiliki angka qty/harga tidak valid.    |");
                continue;
            }

            int qty = Integer.parseInt(strQty);
            long harga = Long.parseLong(strHarga);
            long subtotal = (long) qty * harga;

            System.out.printf("| %-6s | %-18s | %-12s | %3d | %,13d |%n",
                    id, nama, kategori, qty, subtotal);

            totalOmzet += subtotal;
            barisValid++;

            if (subtotal > subtotalTertinggi) {
                subtotalTertinggi = subtotal;
                produkTertinggi = nama + " (" + id + ")";
            }
        }

        System.out.println("+--------+--------------------+--------------+-----+---------------+");
        System.out.println("Transaksi Valid    : " + barisValid + " dari " + daftarBaris.length);
        System.out.printf("Total Omzet        : Rp %,d%n", totalOmzet);
        if (barisValid > 0) {
            System.out.printf("Transaksi Tertinggi: %s -> Rp %,d%n", produkTertinggi, subtotalTertinggi);
        }
    }

    public static boolean adalahAngkaBulat(String teks) {
        if (teks.isEmpty()) {
            return false;
        }
        for (int i = 0; i < teks.length(); i++) {
            if (!Character.isDigit(teks.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
