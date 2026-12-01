package bab11;

import java.util.Scanner;

/**
 * Praktik Terbimbing Bab 11: Operasi Dasar Matriks 2D
 * Mengimplementasikan input matriks, cetak rapi, penjumlahan, dan transpos
 * menggunakan array dua dimensi (int[][]) dan method static secara prosedural.
 */
public class Praktik11_OperasiMatriks2D {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("   PROGRAM OPERASI MATRIKS 2D (M x N)");
        System.out.println("==========================================");

        System.out.print("Masukkan jumlah baris (M): ");
        int baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom (N): ");
        int kolom = input.nextInt();

        if (baris <= 0 || kolom <= 0) {
            System.out.println("Error: Ukuran baris dan kolom harus bilangan bulat positif.");
            input.close();
            return;
        }

        int[][] matriksA = bacaMatriks(input, baris, kolom, "A");
        int[][] matriksB = bacaMatriks(input, baris, kolom, "B");

        int[][] hasilJumlah = jumlahkanMatriks(matriksA, matriksB);
        int[][] transposA = transposMatriks(matriksA);

        System.out.println("\n--- HASIL OPERASI MATRIKS ---");
        cetakMatriks(matriksA, "Matriks A (" + baris + " x " + kolom + ")");
        cetakMatriks(matriksB, "Matriks B (" + baris + " x " + kolom + ")");
        cetakMatriks(hasilJumlah, "Hasil Penjumlahan (A + B)");
        cetakMatriks(transposA, "Hasil Transpos Matriks A (" + kolom + " x " + baris + ")");

        input.close();
    }

    /**
     * Membaca elemen matriks berordo baris x kolom dari pengguna.
     */
    public static int[][] bacaMatriks(Scanner sc, int baris, int kolom, String nama) {
        int[][] matriks = new int[baris][kolom];
        System.out.println("\nMasukkan elemen Matriks " + nama + ":");
        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.print("  " + nama + "[" + i + "][" + j + "] = ");
                matriks[i][j] = sc.nextInt();
            }
        }
        return matriks;
    }

    /**
     * Mencetak matriks 2D secara terformat rata kanan.
     */
    public static void cetakMatriks(int[][] matriks, String judul) {
        System.out.println("\n" + judul + ":");
        for (int i = 0; i < matriks.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.printf("%5d ", matriks[i][j]);
            }
            System.out.println("|");
        }
    }

    /**
     * Menjumlahkan dua matriks berordo sama elemen demi elemen.
     */
    public static int[][] jumlahkanMatriks(int[][] a, int[][] b) {
        int baris = a.length;
        int kolom = a[0].length;
        int[][] hasil = new int[baris][kolom];

        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasil[i][j] = a[i][j] + b[i][j];
            }
        }
        return hasil;
    }

    /**
     * Menghasilkan matriks transpos (menukar baris menjadi kolom).
     */
    public static int[][] transposMatriks(int[][] m) {
        int barisAsal = m.length;
        int kolomAsal = m[0].length;
        int[][] hasil = new int[kolomAsal][barisAsal];

        for (int i = 0; i < barisAsal; i++) {
            for (int j = 0; j < kolomAsal; j++) {
                hasil[j][i] = m[i][j];
            }
        }
        return hasil;
    }
}
