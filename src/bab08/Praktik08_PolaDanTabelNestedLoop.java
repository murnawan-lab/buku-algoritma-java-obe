package bab08;

import java.util.Scanner;

/**
 * Praktik Terbimbing 8.1: Perulangan Bersarang (Nested Loop)
 * Membangkitkan variasi pola geometris dinamis dan tabel referensi perkalian terformat.
 */
public class Praktik08_PolaDanTabelNestedLoop {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("====================================================");
        System.out.println("     PRAKTIK 8.1: POLA & TABEL NESTED LOOP");
        System.out.println("====================================================");

        System.out.print("Masukkan tinggi pola segitiga (misal 5): ");
        int tinggi = input.nextInt();

        // Pola 1: Segitiga siku-siku bintang bertambah
        System.out.println("\n[1] Pola Segitiga Siku-Siku Bintang:");
        for (int baris = 1; baris <= tinggi; baris++) {
            for (int kolom = 1; kolom <= baris; kolom++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Pola 2: Segitiga angka rata kanan
        System.out.println("\n[2] Pola Segitiga Angka Rata Kanan:");
        for (int baris = 1; baris <= tinggi; baris++) {
            // Loop spasi di sisi kiri
            for (int spasi = 1; spasi <= tinggi - baris; spasi++) {
                System.out.print("  ");
            }
            // Loop cetak angka dari 1 hingga nomor baris
            for (int kolom = 1; kolom <= baris; kolom++) {
                System.out.print(kolom + " ");
            }
            System.out.println();
        }

        // Bagian 3: Tabel Perkalian Dua Arah Terformat
        System.out.print("\n[3] Masukkan ukuran tabel perkalian (misal 6): ");
        int ukuran = input.nextInt();

        System.out.println("\nTabel Perkalian " + ukuran + " x " + ukuran + ":");
        System.out.print("    |");
        for (int j = 1; j <= ukuran; j++) {
            System.out.printf("%4d", j);
        }
        System.out.println();

        System.out.print("----+");
        for (int j = 1; j <= ukuran; j++) {
            System.out.print("----");
        }
        System.out.println();

        for (int i = 1; i <= ukuran; i++) {
            System.out.printf("%3d |", i);
            for (int j = 1; j <= ukuran; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }

        System.out.println("====================================================");
        input.close();
    }
}
