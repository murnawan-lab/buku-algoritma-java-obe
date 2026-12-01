package bab04;

import java.util.Scanner;

/**
 * Studi Kasus Terapan 4.1: Aplikasi Checkout Pesan-Antar Makanan Online.
 * Menghitung subtotal, ongkos kirim berbasis jarak, potongan voucher dengan batas
 * maksimum, biaya layanan aplikasi, PPN 11%, serta mencetak struk digital rapi.
 */
public class Kasus04_CheckoutPesanAntar {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Konstanta aturan bisnis platform pesan-antar
        final double ONGKIR_DASAR = 8000.0;
        final double TARIF_PER_KM = 2500.0;
        final double BIAYA_LAYANAN = 3000.0;
        final double TARIF_PPN = 0.11;
        final double AMBANG_HEMAT_MAKSIMAL = 20000.0;

        System.out.println("==========================================================");
        System.out.println("      APLIKASI CHECKOUT PESAN-ANTAR MAKANAN ONLINE        ");
        System.out.println("==========================================================");

        // Tahap Input
        System.out.print("Nama Pelanggan                  : ");
        String namaPelanggan = input.nextLine();

        System.out.print("Nama Restoran / Merchant        : ");
        String namaRestoran = input.nextLine();

        System.out.print("Total Harga Pesanan Makanan (Rp): ");
        double subtotalMakanan = input.nextDouble();

        System.out.print("Jarak Pengantaran (km)          : ");
        double jarakKm = input.nextDouble();

        System.out.print("Persentase Diskon Voucher (%)   : ");
        double persenDiskon = input.nextDouble();

        System.out.print("Maksimal Potongan Voucher (Rp)  : ");
        double maksPotonganVoucher = input.nextDouble();

        System.out.print("Saldo E-Wallet Saat Ini (Rp)    : ");
        double saldoEwallet = input.nextDouble();

        // Tahap Proses (murni ekspresi aritmetika, Math.min, relasional, & logika)
        double ongkosKirim = ONGKIR_DASAR + (jarakKm * TARIF_PER_KM);
        double estimasiDiskon = subtotalMakanan * (persenDiskon / 100.0);

        // Potongan voucher dibatasi agar tidak melebihi batas maksimum voucher
        double potonganVoucher = Math.min(estimasiDiskon, maksPotonganVoucher);

        double subtotalSetelahDiskon = subtotalMakanan - potonganVoucher;
        double nilaiPpn = subtotalSetelahDiskon * TARIF_PPN;
        double totalPembayaran = subtotalSetelahDiskon + ongkosKirim + BIAYA_LAYANAN + nilaiPpn;
        double sisaSaldo = saldoEwallet - totalPembayaran;

        // Evaluasi status transaksi menggunakan operator relasional & logika
        boolean saldoMencukupi = saldoEwallet >= totalPembayaran;
        boolean tercapaiBatasDiskon = estimasiDiskon >= maksPotonganVoucher;
        boolean kategoriHemat = (potonganVoucher >= AMBANG_HEMAT_MAKSIMAL) && saldoMencukupi;

        // Tahap Output (Struk Digital Terformat Rapi)
        System.out.println("\n==========================================================");
        System.out.println("                STRUK DIGITAL PESAN-ANTAR                 ");
        System.out.println("==========================================================");
        System.out.printf("%-22s : %s%n", "Pelanggan", namaPelanggan);
        System.out.printf("%-22s : %s%n", "Merchant", namaRestoran);
        System.out.printf("%-22s : %.1f km%n", "Jarak Antar", jarakKm);
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-38s Rp %,14.2f%n", "Subtotal Pesanan Makanan", subtotalMakanan);
        System.out.printf("%-38s Rp %,14.2f%n",
                String.format("Diskon Voucher (%.0f%%, maks %.0f)", persenDiskon, maksPotonganVoucher),
                -potonganVoucher);
        System.out.printf("%-38s Rp %,14.2f%n", "Subtotal Setelah Diskon", subtotalSetelahDiskon);
        System.out.printf("%-38s Rp %,14.2f%n", "Ongkos Kirim", ongkosKirim);
        System.out.printf("%-38s Rp %,14.2f%n", "Biaya Layanan Aplikasi", BIAYA_LAYANAN);
        System.out.printf("%-38s Rp %,14.2f%n", "PPN (11% dari Subtotal Diskon)", nilaiPpn);
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-38s Rp %,14.2f%n", "TOTAL PEMBAYARAN", totalPembayaran);
        System.out.printf("%-38s Rp %,14.2f%n", "Saldo E-Wallet Awal", saldoEwallet);
        System.out.printf("%-38s Rp %,14.2f%n", "Estimasi Sisa Saldo", sisaSaldo);
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-38s : %b%n", "Status Saldo Mencukupi", saldoMencukupi);
        System.out.printf("%-38s : %b%n", "Potongan Mencapai Plafon Maks.", tercapaiBatasDiskon);
        System.out.printf("%-38s : %b%n", "Badge Transaksi Hemat (>=20rb & Lunas)", kategoriHemat);
        System.out.println("==========================================================");

        input.close();
    }
}
