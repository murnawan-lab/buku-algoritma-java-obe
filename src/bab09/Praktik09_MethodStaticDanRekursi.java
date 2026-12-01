package bab09;

import java.util.Scanner;

/**
 * Praktik Terbimbing 9.1: Pemrograman Modular dengan Method Static & Rekursi
 * Mendemonstrasikan method static void & return, pass-by-value, method overloading,
 * serta perbandingan faktorial iteratif vs rekursif dan deret Fibonacci.
 */
public class Praktik09_MethodStaticDanRekursi {

    // Method static void: mencetak judul terformat
    public static void cetakHeader(String judul) {
        System.out.println("======================================================");
        System.out.println("  " + judul);
        System.out.println("======================================================");
    }

    // Method overloading #1: hitungLuas untuk persegi (1 parameter)
    public static double hitungLuas(double sisi) {
        return sisi * sisi;
    }

    // Method overloading #2: hitungLuas untuk persegi panjang (2 parameter)
    public static double hitungLuas(double panjang, double lebar) {
        return panjang * lebar;
    }

    // Demonstrasi pass-by-value pada tipe primitif
    public static void cobaUbahNilai(int x) {
        System.out.println("  [Di dalam method] Nilai x awal       = " + x);
        x = x + 50;
        System.out.println("  [Di dalam method] Nilai x setelah +50 = " + x);
    }

    // Faktorial versi iteratif (memakai loop for)
    public static long faktorialIteratif(int n) {
        long hasil = 1;
        for (int i = 2; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }

    // Faktorial versi rekursif (memanggil diri sendiri hingga base case)
    public static long faktorialRekursif(int n) {
        if (n <= 1) {
            return 1; // Base case (kondisi berhenti)
        }
        return n * faktorialRekursif(n - 1); // Recursive case
    }

    // Fibonacci versi rekursif (F(0)=0, F(1)=1, F(n)=F(n-1)+F(n-2))
    public static int fibonacciRekursif(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacciRekursif(n - 1) + fibonacciRekursif(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        cetakHeader("PRAKTIK 9.1: METHOD STATIC, OVERLOADING & REKURSI");

        // 1. Demonstrasi Method Overloading
        System.out.println("\n[1] Demonstrasi Method Overloading (hitungLuas):");
        System.out.print("Masukkan sisi persegi (cm)         : ");
        double sisi = input.nextDouble();
        System.out.print("Masukkan panjang persegi panjang   : ");
        double panjang = input.nextDouble();
        System.out.print("Masukkan lebar persegi panjang     : ");
        double lebar = input.nextDouble();

        System.out.printf("Luas Persegi (sisi %.1f)           = %.2f cm^2%n",
                sisi, hitungLuas(sisi));
        System.out.printf("Luas Persegi Panjang (%.1f x %.1f) = %.2f cm^2%n",
                panjang, lebar, hitungLuas(panjang, lebar));

        // 2. Demonstrasi Pass-by-Value
        System.out.println("\n[2] Demonstrasi Pass-by-Value:");
        int nilaiAsli = 25;
        System.out.println("Sebelum pemanggilan method, nilaiAsli = " + nilaiAsli);
        cobaUbahNilai(nilaiAsli);
        System.out.println("Setelah pemanggilan method, nilaiAsli = " + nilaiAsli
                + " (tetap tidak berubah!)");

        // 3. Perbandingan Faktorial Iteratif vs Rekursif
        System.out.println("\n[3] Faktorial Iteratif vs Rekursif:");
        System.out.print("Masukkan bilangan bulat n (0 - 20) : ");
        int nFaktorial = input.nextInt();
        if (nFaktorial < 0 || nFaktorial > 20) {
            System.out.println("-> Nilai di luar rentang aman tipe long (0..20).");
        } else {
            long hasilIter = faktorialIteratif(nFaktorial);
            long hasilRek = faktorialRekursif(nFaktorial);
            System.out.printf("%d! (Iteratif) = %,d%n", nFaktorial, hasilIter);
            System.out.printf("%d! (Rekursif) = %,d%n", nFaktorial, hasilRek);
        }

        // 4. Deret Fibonacci Rekursif
        System.out.println("\n[4] Deret Fibonacci Rekursif:");
        System.out.print("Masukkan jumlah suku Fibonacci (1 - 15): ");
        int jumlahSuku = input.nextInt();
        System.out.print("Deret Fibonacci: ");
        for (int i = 0; i < jumlahSuku; i++) {
            System.out.print(fibonacciRekursif(i));
            if (i < jumlahSuku - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\n======================================================");

        input.close();
    }
}
