package bab11;

import java.util.Scanner;

/**
 * Studi Kasus Terapan Bab 11:
 * Sistem Rekapitulasi Penjualan Multi-Gerai Coffee Shop & Pemetaan Kursi
 * Menggunakan array dua dimensi int[][] untuk penjualan dan char[][] untuk denah kursi.
 */
public class Kasus11_RekapGeraiCoffeeShop {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] namaGerai = {"Gerai Pusat", "Gerai Kampus", "Gerai Stasiun"};
        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};
        final int HARGA_PER_CUP = 25000;

        int[][] penjualan = new int[namaGerai.length][namaHari.length];

        System.out.println("==========================================================");
        System.out.println("  REKAP PENJUALAN MULTI-GERAI & DENAH KURSI COFFEE SHOP");
        System.out.println("==========================================================");

        // Bagian 1: Input data penjualan (jumlah cup) tiap gerai per hari
        for (int i = 0; i < namaGerai.length; i++) {
            System.out.println("\nInput jumlah cup terjual untuk " + namaGerai[i] + ":");
            for (int j = 0; j < namaHari.length; j++) {
                System.out.print("  " + namaHari[j] + ": ");
                int cup = input.nextInt();
                penjualan[i][j] = (cup < 0) ? 0 : cup;
            }
        }

        int[] totalGerai = hitungTotalPerGerai(penjualan);
        int[] totalHari = hitungTotalPerHari(penjualan);
        int idxTerbaik = cariIndeksTerbaik(totalGerai);

        cetakLaporanPenjualan(namaGerai, namaHari, penjualan, totalGerai, totalHari, idxTerbaik, HARGA_PER_CUP);

        // Bagian 2: Pemetaan ketersediaan kursi area dine-in (3 baris x 4 kolom)
        char[][] denahKursi = {
            {'O', 'X', 'O', 'O'},
            {'O', 'O', 'X', 'O'},
            {'X', 'O', 'O', 'O'}
        };

        System.out.println("\n----------------------------------------------------------");
        System.out.println("PEMETAAN KURSI DINE-IN (O = Kosong, X = Terisi)");
        tampilkanDenahKursi(denahKursi);

        System.out.print("Pilih nomor baris kursi yang ingin dipesan (1-3): ");
        int pilihBaris = input.nextInt() - 1;
        System.out.print("Pilih nomor kolom kursi yang ingin dipesan (1-4): ");
        int pilihKolom = input.nextInt() - 1;

        if (pilihBaris < 0 || pilihBaris >= denahKursi.length
                || pilihKolom < 0 || pilihKolom >= denahKursi[0].length) {
            System.out.println("Status: Posisi kursi di luar jangkauan denah.");
        } else if (denahKursi[pilihBaris][pilihKolom] == 'X') {
            System.out.println("Status: Maaf, kursi Baris " + (pilihBaris + 1)
                    + " Kolom " + (pilihKolom + 1) + " sudah terisi.");
        } else {
            denahKursi[pilihBaris][pilihKolom] = 'X';
            System.out.println("Status: Reservasi kursi Baris " + (pilihBaris + 1)
                    + " Kolom " + (pilihKolom + 1) + " BERHASIL.");
        }

        System.out.println("\nDenah Kursi Terbaru:");
        tampilkanDenahKursi(denahKursi);
        System.out.println("Sisa kursi kosong tersedia: " + hitungKursiKosong(denahKursi) + " kursi.");

        input.close();
    }

    public static int[] hitungTotalPerGerai(int[][] data) {
        int[] total = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            int jumlah = 0;
            for (int j = 0; j < data[i].length; j++) {
                jumlah += data[i][j];
            }
            total[i] = jumlah;
        }
        return total;
    }

    public static int[] hitungTotalPerHari(int[][] data) {
        int jumlahKolom = data[0].length;
        int[] total = new int[jumlahKolom];
        for (int j = 0; j < jumlahKolom; j++) {
            int jumlah = 0;
            for (int i = 0; i < data.length; i++) {
                jumlah += data[i][j];
            }
            total[j] = jumlah;
        }
        return total;
    }

    public static int cariIndeksTerbaik(int[] totalGerai) {
        int indeksMaks = 0;
        for (int i = 1; i < totalGerai.length; i++) {
            if (totalGerai[i] > totalGerai[indeksMaks]) {
                indeksMaks = i;
            }
        }
        return indeksMaks;
    }

    public static void cetakLaporanPenjualan(
            String[] gerai, String[] hari, int[][] data,
            int[] totalGerai, int[] totalHari, int idxTerbaik, int hargaPerCup) {
        System.out.println("\n==========================================================");
        System.out.println("          TABEL REKAPITULASI PENJUALAN (CUP)");
        System.out.println("==========================================================");
        System.out.printf("%-15s", "Gerai");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%7s", hari[j]);
        }
        System.out.printf("%8s%n", "Total");
        System.out.println("----------------------------------------------------------");

        int totalKeseluruhan = 0;
        for (int i = 0; i < gerai.length; i++) {
            System.out.printf("%-15s", gerai[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%7d", data[i][j]);
            }
            System.out.printf("%8d%n", totalGerai[i]);
            totalKeseluruhan += totalGerai[i];
        }

        System.out.println("----------------------------------------------------------");
        System.out.printf("%-15s", "Total/Hari");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%7d", totalHari[j]);
        }
        System.out.printf("%8d%n", totalKeseluruhan);
        System.out.println("==========================================================");

        int hariTertinggi = cariIndeksTerbaik(totalHari);
        long omzetTotal = (long) totalKeseluruhan * hargaPerCup;
        System.out.println("Gerai Terbaik   : " + gerai[idxTerbaik]
                + " (" + totalGerai[idxTerbaik] + " cup)");
        System.out.println("Hari Paling Ramai: " + hari[hariTertinggi]
                + " (" + totalHari[hariTertinggi] + " cup)");
        System.out.printf("Estimasi Omzet  : Rp %,d%n", omzetTotal);
    }

    public static void tampilkanDenahKursi(char[][] denah) {
        System.out.print("        ");
        for (int j = 0; j < denah[0].length; j++) {
            System.out.printf("K%d  ", (j + 1));
        }
        System.out.println();
        for (int i = 0; i < denah.length; i++) {
            System.out.printf("Baris %d ", (i + 1));
            for (int j = 0; j < denah[i].length; j++) {
                System.out.printf("[%c] ", denah[i][j]);
            }
            System.out.println();
        }
    }

    public static int hitungKursiKosong(char[][] denah) {
        int kosong = 0;
        for (int i = 0; i < denah.length; i++) {
            for (int j = 0; j < denah[i].length; j++) {
                if (denah[i][j] == 'O') {
                    kosong++;
                }
            }
        }
        return kosong;
    }
}
