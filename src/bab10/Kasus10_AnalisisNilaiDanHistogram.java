package bab10;

import java.util.Scanner;

/**
 * Studi Kasus Terapan 10.1:
 * Sistem Rekapitulasi Nilai Kelas & Histogram Teks menggunakan Array Paralel
 * (String[] namaMahasiswa dan double[] nilaiAkhir) secara prosedural murni.
 */
public class Kasus10_AnalisisNilaiDanHistogram {

    public static double hitungRataRata(double[] nilai) {
        double total = 0.0;
        for (double v : nilai) {
            total += v;
        }
        return nilai.length > 0 ? total / nilai.length : 0.0;
    }

    public static int cariIndeksTertinggi(double[] nilai) {
        int idx = 0;
        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] > nilai[idx]) {
                idx = i;
            }
        }
        return idx;
    }

    public static int cariIndeksTerendah(double[] nilai) {
        int idx = 0;
        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] < nilai[idx]) {
                idx = i;
            }
        }
        return idx;
    }

    public static char konversiGrade(double skor) {
        if (skor >= 85.0) {
            return 'A';
        } else if (skor >= 70.0) {
            return 'B';
        } else if (skor >= 55.0) {
            return 'C';
        } else if (skor >= 45.0) {
            return 'D';
        } else {
            return 'E';
        }
    }

    // Mencetak batang ASCII sesuai skala nilai (1 '#' per 5 poin)
    public static String buatBatangSkor(double skor) {
        int jumlahTanda = (int) Math.round(skor / 5.0);
        String batang = "";
        for (int i = 0; i < jumlahTanda; i++) {
            batang += "#";
        }
        return batang;
    }

    // Mencetak histogram distribusi frekuensi grade A..E
    public static void cetakHistogramDistribusi(double[] daftarNilai) {
        char[] labelGrade = {'A', 'B', 'C', 'D', 'E'};
        String[] rentang = {"85 - 100", "70 - 84 ", "55 - 69 ", "45 - 54 ", " 0 - 44 "};
        int[] frekuensi = new int[5];

        for (double skor : daftarNilai) {
            char g = konversiGrade(skor);
            switch (g) {
                case 'A' -> frekuensi[0]++;
                case 'B' -> frekuensi[1]++;
                case 'C' -> frekuensi[2]++;
                case 'D' -> frekuensi[3]++;
                default  -> frekuensi[4]++;
            }
        }

        System.out.println("\n--- HISTOGRAM DISTRIBUSI NILAI KELAS ---");
        for (int i = 0; i < labelGrade.length; i++) {
            System.out.printf("Grade %c (%s) | %2d mhs | ",
                    labelGrade[i], rentang[i], frekuensi[i]);
            for (int b = 0; b < frekuensi[i]; b++) {
                System.out.print("### ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==============================================================");
        System.out.println("    SISTEM ANALISIS NILAI KELAS & HISTOGRAM (ARRAY PARALEL)");
        System.out.println("==============================================================");

        System.out.print("Masukkan jumlah mahasiswa dalam kelas: ");
        int n = input.nextInt();

        // Array paralel: indeks i menghubungkan namaMahasiswa[i] dengan nilaiAkhir[i]
        String[] namaMahasiswa = new String[n];
        double[] nilaiAkhir = new double[n];

        for (int i = 0; i < n; i++) {
            input.nextLine(); // Bersihkan buffer newline
            System.out.println("\nData Mahasiswa ke-" + (i + 1) + ":");
            System.out.print("  Nama Lengkap      : ");
            namaMahasiswa[i] = input.nextLine();

            double skor;
            do {
                System.out.print("  Nilai Akhir (0-100): ");
                skor = input.nextDouble();
                if (skor < 0 || skor > 100) {
                    System.out.println("  -> Nilai harus antara 0 sampai 100.");
                }
            } while (skor < 0 || skor > 100);
            nilaiAkhir[i] = skor;
        }

        // Hitung statistik agregat
        double rataKelas = hitungRataRata(nilaiAkhir);
        int idxTertinggi = cariIndeksTertinggi(nilaiAkhir);
        int idxTerendah = cariIndeksTerendah(nilaiAkhir);
        int jumlahLulus = 0;

        System.out.println("\n==============================================================");
        System.out.println("                  REKAPITULASI NILAI KELAS");
        System.out.println("==============================================================");
        System.out.printf("%-3s | %-18s | %6s | %-5s | %-7s | %s%n",
                "No", "Nama Mahasiswa", "Nilai", "Grade", "Status", "Grafik (1#=5pt)");
        System.out.println("----+--------------------+--------+-------+---------+---------------------");

        for (int i = 0; i < n; i++) {
            char grade = konversiGrade(nilaiAkhir[i]);
            String status = (nilaiAkhir[i] >= 55.0) ? "LULUS" : "REMIDI";
            if (nilaiAkhir[i] >= 55.0) {
                jumlahLulus++;
            }
            System.out.printf("%3d | %-18s | %6.1f |   %c   | %-7s | %s%n",
                    (i + 1), namaMahasiswa[i], nilaiAkhir[i], grade,
                    status, buatBatangSkor(nilaiAkhir[i]));
        }

        double persenLulus = (n > 0) ? (jumlahLulus * 100.0 / n) : 0.0;

        System.out.println("--------------------------------------------------------------");
        System.out.printf("Rata-Rata Kelas     : %.2f%n", rataKelas);
        System.out.printf("Nilai Tertinggi     : %.1f (%s)%n",
                nilaiAkhir[idxTertinggi], namaMahasiswa[idxTertinggi]);
        System.out.printf("Nilai Terendah      : %.1f (%s)%n",
                nilaiAkhir[idxTerendah], namaMahasiswa[idxTerendah]);
        System.out.printf("Tingkat Kelulusan   : %d/%d mahasiswa (%.1f%%)%n",
                jumlahLulus, n, persenLulus);

        cetakHistogramDistribusi(nilaiAkhir);
        System.out.println("==============================================================");

        input.close();
    }
}
