package ujian;

import java.util.Scanner;

/**
 * Kunci Jawaban Soal Pemrograman UTS Paket B (Cakupan Bab 1 - Bab 7).
 * Kasus: Kalkulator Tagihan Air Bersih Progresif Multi-Pelanggan.
 */
public class UtsPaketB_TagihanAirDanDenda {
    public static void main(String[] args) {
        final double BIAYA_ADMIN = 12500.0;
        final double DENDA_TELAT = 15000.0;
        Scanner input = new Scanner(System.in);

        System.out.println("======================================================");
        System.out.println("   REKAP TAGIHAN AIR BERSIH PROGRESIF (UTS B)");
        System.out.println("======================================================");
        System.out.print("Masukkan jumlah pelanggan: ");
        int n = Integer.parseInt(input.nextLine().trim());

        double grandTotal = 0.0;
        int jumlahDenda = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Pelanggan ke-" + i + " ---");
            System.out.print("Nama pelanggan              : ");
            String nama = input.nextLine().trim();
            System.out.print("Golongan (R=Rumah, N=Niaga) : ");
            String gol = input.nextLine().trim().toUpperCase();
            System.out.print("Pemakaian air (m3)          : ");
            int m3 = Integer.parseInt(input.nextLine().trim());
            System.out.print("Terlambat bayar? (Y/T)      : ");
            String telat = input.nextLine().trim();

            double tarifDasar = switch (gol) {
                case "R" -> 3500.0;
                case "N" -> 6000.0;
                default -> 4500.0;
            };

            double biayaAir;
            if (m3 <= 10) {
                biayaAir = m3 * tarifDasar;
            } else if (m3 <= 25) {
                biayaAir = (10 * tarifDasar) + ((m3 - 10) * tarifDasar * 1.25);
            } else {
                biayaAir = (10 * tarifDasar) + (15 * tarifDasar * 1.25) + ((m3 - 25) * tarifDasar * 1.50);
            }

            double denda = "Y".equalsIgnoreCase(telat) ? DENDA_TELAT : 0.0;
            if (denda > 0) {
                jumlahDenda++;
            }
            double totalTagihan = biayaAir + BIAYA_ADMIN + denda;
            grandTotal += totalTagihan;

            System.out.printf("%-16s | Gol:%-2s | %3d m3 | Tagihan: Rp%,10.0f%n",
                    nama, gol, m3, totalTagihan);
        }

        System.out.println("------------------------------------------------------");
        System.out.printf("Total Pelanggan Terproses : %d orang (denda: %d)%n", n, jumlahDenda);
        System.out.printf("Akumulasi Total Tagihan   : Rp%,12.0f%n", grandTotal);
        System.out.println("======================================================");
        input.close();
    }
}
