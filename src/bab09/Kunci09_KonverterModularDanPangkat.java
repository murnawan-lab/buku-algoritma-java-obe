package bab09;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 9:
 * Konverter Suhu Modular (dengan Method Overloading) dan
 * Kalkulator Perpangkatan Bilangan Bulat (Iteratif vs Rekursif).
 */
public class Kunci09_KonverterModularDanPangkat {

    // Method overloading #1: konversi suhu dari Celsius ke Fahrenheit (default)
    public static double konversiSuhu(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    // Method overloading #2: konversi suhu dari Celsius ke skala target ('F', 'K', 'R')
    public static double konversiSuhu(double celsius, char skalaTujuan) {
        return switch (Character.toUpperCase(skalaTujuan)) {
            case 'F' -> (celsius * 9.0 / 5.0) + 32.0;
            case 'K' -> celsius + 273.15;
            case 'R' -> celsius * 4.0 / 5.0;
            default  -> celsius;
        };
    }

    // Method perpangkatan iteratif (basis^eksponen, eksponen >= 0)
    public static long pangkatIteratif(int basis, int eksponen) {
        long hasil = 1;
        for (int i = 1; i <= eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }

    // Method perpangkatan rekursif (basis^eksponen, eksponen >= 0)
    public static long pangkatRekursif(int basis, int eksponen) {
        if (eksponen == 0) {
            return 1; // Base case: a^0 = 1
        }
        return basis * pangkatRekursif(basis, eksponen - 1);
    }

    // Method void menampilkan tabel hasil konversi suhu
    public static void cetakLaporanSuhu(double celsius) {
        System.out.println("\n--- Hasil Konversi Suhu ---");
        System.out.printf("Celsius    : %.2f C%n", celsius);
        System.out.printf("Fahrenheit : %.2f F (via overload 1 parameter)%n",
                konversiSuhu(celsius));
        System.out.printf("Kelvin     : %.2f K (via overload 2 parameter)%n",
                konversiSuhu(celsius, 'K'));
        System.out.printf("Reamur     : %.2f R (via overload 2 parameter)%n",
                konversiSuhu(celsius, 'R'));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("======================================================");
        System.out.println("   KONVERTER SUHU MODULAR & PERPANGKATAN REKURSIF");
        System.out.println("======================================================");

        // Bagian 1: Konversi Suhu Modular
        System.out.print("Masukkan suhu dalam Celsius: ");
        double suhuC = input.nextDouble();
        cetakLaporanSuhu(suhuC);

        // Bagian 2: Perpangkatan Iteratif vs Rekursif
        System.out.println("\n--- Kalkulator Perpangkatan (a^b) ---");
        System.out.print("Masukkan bilangan basis (a)        : ");
        int basis = input.nextInt();

        int eksponen;
        do {
            System.out.print("Masukkan eksponen non-negatif (b)  : ");
            eksponen = input.nextInt();
            if (eksponen < 0) {
                System.out.println("-> Eksponen harus >= 0.");
            }
        } while (eksponen < 0);

        long hasilIter = pangkatIteratif(basis, eksponen);
        long hasilRek = pangkatRekursif(basis, eksponen);

        System.out.printf("Hasil %d^%d (Iteratif) = %,d%n", basis, eksponen, hasilIter);
        System.out.printf("Hasil %d^%d (Rekursif) = %,d%n", basis, eksponen, hasilRek);
        System.out.println("Status konsistensi   = "
                + (hasilIter == hasilRek ? "COCOK (VALID)" : "BERBEDA"));
        System.out.println("======================================================");

        input.close();
    }
}
