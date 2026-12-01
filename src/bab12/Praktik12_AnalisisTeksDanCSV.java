package bab12;

import java.util.Scanner;

/**
 * Praktik Terbimbing Bab 12: Analisis Teks (String & char[]) dan Parsing CSV
 * Mempraktikkan equals, substring, charAt, char[], hitung kata/vokal/palindrom,
 * serta pemecahan baris CSV (kode,nama,harga) menggunakan split().
 */
public class Praktik12_AnalisisTeksDanCSV {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("====================================================");
        System.out.println("   PRAKTIK ANALISIS TEKS (STRING) & PARSING CSV");
        System.out.println("====================================================");

        // Bagian 1: Analisis Kalimat
        System.out.print("Masukkan sebuah kalimat atau frasa: ");
        String kalimat = input.nextLine().trim();

        System.out.println("\n--- HASIL ANALISIS TEKS ---");
        System.out.println("Teks asli         : \"" + kalimat + "\"");
        System.out.println("Panjang karakter  : " + kalimat.length());

        if (kalimat.length() >= 5) {
            System.out.println("Cuplikan (0..5)   : \"" + kalimat.substring(0, 5) + "\"");
        }
        if (kalimat.length() > 0) {
            System.out.println("Karakter pertama  : '" + kalimat.charAt(0) + "'");
            System.out.println("Karakter terakhir : '" + kalimat.charAt(kalimat.length() - 1) + "'");
        }

        // Demonstrasi perbandingan String yang benar
        String kataKunci = "Java";
        boolean samaPersis = kalimat.equals(kataKunci);
        boolean samaAbaikanKasus = kalimat.equalsIgnoreCase(kataKunci);
        System.out.println("equals(\"Java\")          : " + samaPersis);
        System.out.println("equalsIgnoreCase(\"Java\"): " + samaAbaikanKasus);

        int jumlahKata = hitungJumlahKata(kalimat);
        int jumlahVokal = hitungVokal(kalimat);
        int jumlahKonsonan = hitungKonsonan(kalimat);
        boolean palindrom = cekPalindrom(kalimat);

        System.out.println("Jumlah kata       : " + jumlahKata);
        System.out.println("Jumlah huruf vokal: " + jumlahVokal);
        System.out.println("Jumlah konsonan   : " + jumlahKonsonan);
        System.out.println("Apakah palindrom? : " + (palindrom ? "YA" : "TIDAK"));

        // Bagian 2: Parsing Baris CSV (kode,nama,harga)
        System.out.println("\n--- PARSING DATA PRODUK FORMAT CSV ---");
        System.out.print("Masukkan jumlah baris CSV produk: ");
        int jumlahBaris = input.nextInt();
        input.nextLine(); // Membersihkan karakter newline pada buffer Scanner

        String[] barisCsv = new String[jumlahBaris];
        for (int i = 0; i < jumlahBaris; i++) {
            System.out.print("Baris CSV ke-" + (i + 1) + " (kode,nama,harga): ");
            barisCsv[i] = input.nextLine();
        }

        prosesDanCetakCsv(barisCsv);
        input.close();
    }

    public static int hitungJumlahKata(String teks) {
        if (teks.isEmpty()) {
            return 0;
        }
        // Memecah berdasarkan satu atau lebih spasi
        String[] potongan = teks.trim().split("\\s+");
        return potongan.length;
    }

    public static int hitungVokal(String teks) {
        int jumlah = 0;
        char[] karakter = teks.toLowerCase().toCharArray();
        for (int i = 0; i < karakter.length; i++) {
            char c = karakter[i];
            if (c == 'a' || c == 'i' || c == 'u' || c == 'e' || c == 'o') {
                jumlah++;
            }
        }
        return jumlah;
    }

    public static int hitungKonsonan(String teks) {
        int jumlah = 0;
        char[] karakter = teks.toLowerCase().toCharArray();
        for (int i = 0; i < karakter.length; i++) {
            char c = karakter[i];
            if (Character.isLetter(c)
                    && c != 'a' && c != 'i' && c != 'u' && c != 'e' && c != 'o') {
                jumlah++;
            }
        }
        return jumlah;
    }

    public static boolean cekPalindrom(String teks) {
        // Mengambil hanya huruf dan angka agar spasi/tanda baca diabaikan
        char[] mentah = teks.toLowerCase().toCharArray();
        char[] bersih = new char[mentah.length];
        int panjangBersih = 0;

        for (int i = 0; i < mentah.length; i++) {
            if (Character.isLetterOrDigit(mentah[i])) {
                bersih[panjangBersih] = mentah[i];
                panjangBersih++;
            }
        }

        if (panjangBersih == 0) {
            return false;
        }

        for (int i = 0; i < panjangBersih / 2; i++) {
            if (bersih[i] != bersih[panjangBersih - 1 - i]) {
                return false;
            }
        }
        return true;
    }

    public static void prosesDanCetakCsv(String[] barisCsv) {
        System.out.println("\n+----------+------------------------+----------------+");
        System.out.printf("| %-8s | %-22s | %14s |%n", "KODE", "NAMA PRODUK", "HARGA (Rp)");
        System.out.println("+----------+------------------------+----------------+");

        double totalHarga = 0.0;
        int dataValid = 0;

        for (int i = 0; i < barisCsv.length; i++) {
            String[] kolom = barisCsv[i].split(",");
            if (kolom.length != 3) {
                System.out.println("| [LEWATI] Format tidak valid pada baris ke-" + (i + 1) + "         |");
                continue;
            }

            String kode = kolom[0].trim();
            String nama = kolom[1].trim();
            double harga = Double.parseDouble(kolom[2].trim());

            System.out.printf("| %-8s | %-22s | %,14.0f |%n", kode, nama, harga);
            totalHarga += harga;
            dataValid++;
        }

        System.out.println("+----------+------------------------+----------------+");
        System.out.printf("Total produk valid: %d | Total nilai: Rp %,.0f%n", dataValid, totalHarga);
    }
}
