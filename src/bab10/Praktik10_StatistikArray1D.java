package bab10;

import java.util.Scanner;

/**
 * Praktik Terbimbing 10.1: Pengolahan Statistik Dasar pada Array Satu Dimensi
 * Mendemonstrasikan deklarasi double[], pengisian, iterasi for & for-each,
 * pencarian min/maks beserta indeksnya, dan pengiriman array ke method static.
 */
public class Praktik10_StatistikArray1D {

    // Menghitung jumlah total seluruh elemen menggunakan enhanced for (for-each)
    public static double hitungTotal(double[] data) {
        double total = 0.0;
        for (double nilai : data) {
            total += nilai;
        }
        return total;
    }

    // Menghitung rata-rata elemen array
    public static double hitungRataRata(double[] data) {
        if (data.length == 0) {
            return 0.0;
        }
        return hitungTotal(data) / data.length;
    }

    // Mencari INDEKS nilai maksimum (wajib pakai loop for berindeks)
    public static int cariIndeksMaks(double[] data) {
        int indeksMaks = 0;
        for (int i = 1; i < data.length; i++) {
            if (data[i] > data[indeksMaks]) {
                indeksMaks = i;
            }
        }
        return indeksMaks;
    }

    // Mencari INDEKS nilai minimum
    public static int cariIndeksMin(double[] data) {
        int indeksMin = 0;
        for (int i = 1; i < data.length; i++) {
            if (data[i] < data[indeksMin]) {
                indeksMin = i;
            }
        }
        return indeksMin;
    }

    // Menghitung banyaknya elemen yang nilainya >= rata-rata
    public static int hitungDiAtasRataRata(double[] data, double rataRata) {
        int jumlah = 0;
        for (double nilai : data) {
            if (nilai >= rataRata) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("======================================================");
        System.out.println("   PRAKTIK 10.1: STATISTIK DASAR ARRAY 1 DIMENSI");
        System.out.println("======================================================");

        int jumlahData;
        do {
            System.out.print("Masukkan banyaknya data skor (1 - 50): ");
            jumlahData = input.nextInt();
            if (jumlahData < 1 || jumlahData > 50) {
                System.out.println("-> Jumlah data harus antara 1 sampai 50.");
            }
        } while (jumlahData < 1 || jumlahData > 50);

        // Deklarasi dan alokasi array satu dimensi bertipe double
        double[] daftarSkor = new double[jumlahData];

        // Pengisian elemen array memakai loop for (indeks 0 .. length - 1)
        System.out.println("\nMasukkan " + jumlahData + " skor praktikum:");
        for (int i = 0; i < daftarSkor.length; i++) {
            System.out.printf("  Skor indeks [%d] (Data ke-%d): ", i, (i + 1));
            daftarSkor[i] = input.nextDouble();
        }

        // Menampilkan isi array
        System.out.print("\nIsi Array daftarSkor: [");
        for (int i = 0; i < daftarSkor.length; i++) {
            System.out.printf("%.1f", daftarSkor[i]);
            if (i < daftarSkor.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        // Pemanggilan method static pengolah array
        double total = hitungTotal(daftarSkor);
        double rataRata = hitungRataRata(daftarSkor);
        int idxMaks = cariIndeksMaks(daftarSkor);
        int idxMin = cariIndeksMin(daftarSkor);
        int diAtasRata = hitungDiAtasRataRata(daftarSkor, rataRata);

        System.out.println("\n---------------- RINGKASAN STATISTIK -----------------");
        System.out.printf("Jumlah Elemen (length) : %d%n", daftarSkor.length);
        System.out.printf("Total Akumulasi        : %.2f%n", total);
        System.out.printf("Nilai Rata-Rata        : %.2f%n", rataRata);
        System.out.printf("Nilai Maksimum         : %.2f (pada indeks [%d])%n",
                daftarSkor[idxMaks], idxMaks);
        System.out.printf("Nilai Minimum          : %.2f (pada indeks [%d])%n",
                daftarSkor[idxMin], idxMin);
        System.out.printf("Jumlah >= Rata-Rata    : %d data%n", diAtasRata);
        System.out.println("======================================================");

        input.close();
    }
}
