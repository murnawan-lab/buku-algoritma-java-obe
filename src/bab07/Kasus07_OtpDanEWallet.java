package bab07;

import java.util.Scanner;

/**
 * Studi Kasus Terapan 7.1:
 * Simulasi Verifikasi OTP (Maksimal 3 Percobaan) dan Menu Rekap Transaksi
 * Harian Dompet Digital (E-Wallet).
 */
public class Kasus07_OtpDanEWallet {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int KODE_OTP_BENAR = 482910;
        final int MAKS_PERCOBAAN = 3;

        System.out.println("====================================================");
        System.out.println("      DOMPET DIGITAL KAMPUS (E-WALLET CLI)");
        System.out.println("====================================================");
        System.out.println("Kode OTP telah dikirim ke nomor terdaftar Anda.");

        // Tahap 1: Verifikasi OTP dengan batas maksimal 3 percobaan
        int percobaan = 0;
        boolean aksesDisetujui = false;

        while (percobaan < MAKS_PERCOBAAN) {
            percobaan++;
            System.out.print("Masukkan 6 digit kode OTP (Percobaan "
                    + percobaan + "/" + MAKS_PERCOBAAN + "): ");
            int otpInput = input.nextInt();

            if (otpInput == KODE_OTP_BENAR) {
                aksesDisetujui = true;
                System.out.println("-> Verifikasi OTP berhasil! Selamat datang.");
                break;
            } else {
                int sisa = MAKS_PERCOBAAN - percobaan;
                if (sisa > 0) {
                    System.out.println("-> Kode OTP salah. Sisa percobaan: " + sisa);
                }
            }
        }

        if (!aksesDisetujui) {
            System.out.println("\n[PERINGATAN] Akun dikunci sementara karena 3x gagal OTP.");
            System.out.println("Silakan hubungi layanan bantuan kampus.");
            input.close();
            return;
        }

        // Tahap 2: Menu Rekap Transaksi Harian menggunakan do-while
        double saldo = 150000.0;
        double totalTopUp = 0.0;
        double totalBelanja = 0.0;
        int jumlahTransaksi = 0;
        int pilihan;

        do {
            System.out.println("\n----------------------------------------------------");
            System.out.printf("Saldo Aktif Saat Ini: Rp %,.2f%n", saldo);
            System.out.println("Menu Layanan E-Wallet:");
            System.out.println("  1. Isi Saldo (Top-Up)");
            System.out.println("  2. Bayar Transaksi / QRIS");
            System.out.println("  3. Lihat Rekap Transaksi Harian");
            System.out.println("  4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1 -> {
                    System.out.print("Masukkan nominal Top-Up (Rp): ");
                    double nominalTopUp = input.nextDouble();
                    if (nominalTopUp <= 0) {
                        System.out.println("-> Gagal: Nominal Top-Up harus lebih dari 0.");
                    } else {
                        saldo += nominalTopUp;
                        totalTopUp += nominalTopUp;
                        jumlahTransaksi++;
                        System.out.printf("-> Top-Up berhasil sebesar Rp %,.2f%n", nominalTopUp);
                    }
                }
                case 2 -> {
                    System.out.print("Masukkan nominal pembayaran (Rp): ");
                    double nominalBayar = input.nextDouble();
                    if (nominalBayar <= 0) {
                        System.out.println("-> Gagal: Nominal pembayaran harus lebih dari 0.");
                    } else if (nominalBayar > saldo) {
                        System.out.printf("-> Gagal: Saldo tidak mencukupi (kurang Rp %,.2f).%n",
                                (nominalBayar - saldo));
                    } else {
                        saldo -= nominalBayar;
                        totalBelanja += nominalBayar;
                        jumlahTransaksi++;
                        System.out.printf("-> Pembayaran Rp %,.2f berhasil.%n", nominalBayar);
                    }
                }
                case 3 -> {
                    System.out.println("\n========= REKAP TRANSAKSI HARIAN =========");
                    System.out.printf("Total Transaksi Berhasil : %d kali%n", jumlahTransaksi);
                    System.out.printf("Total Dana Masuk (TopUp) : Rp %,.2f%n", totalTopUp);
                    System.out.printf("Total Dana Keluar (Bayar): Rp %,.2f%n", totalBelanja);
                    System.out.printf("Saldo Akhir              : Rp %,.2f%n", saldo);
                    System.out.println("==========================================");
                }
                case 4 -> System.out.println("-> Terima kasih telah menggunakan E-Wallet Kampus.");
                default -> System.out.println("-> Pilihan tidak valid! Masukkan angka 1 sampai 4.");
            }
        } while (pilihan != 4);

        System.out.println("Sesi berakhir dengan aman.");
        input.close();
    }
}
