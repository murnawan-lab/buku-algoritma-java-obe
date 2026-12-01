package ujian;

import java.util.Scanner;

/**
 * Kunci Jawaban Soal Pemrograman UTS Paket A (Cakupan Bab 1 - Bab 7).
 * Kasus: Sistem Rekap Tarif Parkir Digital Multi-Kendaraan.
 * Paradigma: Pemrograman terstruktur murni (tanpa OOP kustom, tanpa ArrayList).
 */
public class UtsPaketA_KasirParkirDigital {
    public static void main(String[] args) {
        final double DISKON_MEMBER = 0.15;
        Scanner input = new Scanner(System.in);

        int totalKendaraan = 0;
        double totalPendapatan = 0.0;
        String lanjut;

        System.out.println("===================================================");
        System.out.println("      SISTEM PARKIR DIGITAL KAMPUS (UTS A)");
        System.out.println("===================================================");

        do {
            System.out.print("Jenis kendaraan (1=Motor, 2=Mobil, 3=Bus): ");
            int jenis = Integer.parseInt(input.nextLine().trim());

            System.out.print("Lama parkir (jam, minimal 1): ");
            int jam = Integer.parseInt(input.nextLine().trim());
            if (jam < 1) {
                jam = 1;
            }

            System.out.print("Status member kampus (Y/T): ");
            String member = input.nextLine().trim();

            int tarifJamPertama = switch (jenis) {
                case 1 -> 3000;
                case 2 -> 5000;
                case 3 -> 10000;
                default -> 0;
            };
            int tarifBerikutnya = switch (jenis) {
                case 1 -> 2000;
                case 2 -> 3500;
                case 3 -> 6000;
                default -> 0;
            };
            String namaJenis = switch (jenis) {
                case 1 -> "Motor";
                case 2 -> "Mobil";
                case 3 -> "Bus";
                default -> "Tidak Valid";
            };

            if (tarifJamPertama == 0) {
                System.out.println("Jenis kendaraan tidak dikenal! Transaksi dilewati.");
            } else {
                double biaya = tarifJamPertama + (jam - 1) * tarifBerikutnya;
                if (jam > 8) {
                    biaya = Math.min(biaya, tarifJamPertama * 6.0); // plafon harian
                }
                double potongan = "Y".equalsIgnoreCase(member) ? biaya * DISKON_MEMBER : 0.0;
                double bayar = biaya - potongan;

                totalKendaraan++;
                totalPendapatan += bayar;

                System.out.printf("-> %-8s | %2d jam | Biaya: Rp%,9.0f | Diskon: Rp%,8.0f | Bayar: Rp%,9.0f%n",
                        namaJenis, jam, biaya, potongan, bayar);
            }

            System.out.print("Input kendaraan berikutnya? (Y/T): ");
            lanjut = input.nextLine().trim();
        } while ("Y".equalsIgnoreCase(lanjut));

        System.out.println("---------------------------------------------------");
        System.out.printf("Total Kendaraan Dilayani : %d unit%n", totalKendaraan);
        System.out.printf("Total Pendapatan Shift   : Rp%,12.0f%n", totalPendapatan);
        System.out.println("===================================================");
        input.close();
    }
}
