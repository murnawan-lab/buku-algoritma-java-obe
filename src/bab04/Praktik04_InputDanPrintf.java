package bab04;

import java.util.Scanner;

/**
 * Praktik Terbimbing 4.1: Input Data Interaktif, Operator, dan Pemformatan printf.
 * Mendemonstrasikan pembacaan beragam tipe data dengan Scanner, penanganan buffer
 * nextLine(), penggunaan operator aritmetika/penugasan/relasional/logika,
 * serta pencetakan tabel rapi menggunakan System.out.printf().
 */
public class Praktik04_InputDanPrintf {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Konstanta tarif pajak dan batas syarat promo
        final double TARIF_PPN = 0.11;
        final double MIN_BELANJA_BONUS = 100000.0;

        System.out.println("=======================================================");
        System.out.println("   PRAKTIK 4.1: INPUT INTERAKTIF, OPERATOR, & PRINTF   ");
        System.out.println("=======================================================");

        // 1. Membaca angka terlebih dahulu, lalu membersihkan buffer sebelum nextLine()
        System.out.print("Masukkan ID Transaksi (bilangan bulat) : ");
        int idTransaksi = input.nextInt();

        // SOLUSI BUFFER: membuang sisa karakter newline ('\n') setelah nextInt()
        input.nextLine();

        System.out.print("Masukkan Nama Pelanggan                : ");
        String namaPelanggan = input.nextLine();

        System.out.print("Masukkan Nama Barang                   : ");
        String namaBarang = input.nextLine();

        System.out.print("Masukkan Harga Satuan (Rp)             : ");
        double hargaSatuan = input.nextDouble();

        System.out.print("Masukkan Jumlah Beli (unit)            : ");
        int jumlahBeli = input.nextInt();

        System.out.print("Apakah Anggota Member? (true/false)    : ");
        boolean statusMember = input.nextBoolean();

        // 2. Operasi Aritmetika & Penugasan Majemuk
        double subtotal = hargaSatuan * jumlahBeli;
        double ppn = subtotal * TARIF_PPN;

        double totalBayar = subtotal;
        totalBayar += ppn; // Penugasan majemuk: totalBayar = totalBayar + ppn

        // Operator modulus (%) dan pembagian bulat untuk menghitung paket dus (isi 6)
        int jumlahDusPenuh = jumlahBeli / 6;
        int sisaUnitEceran = jumlahBeli % 6;

        // 3. Operasi Relasional & Logika (menghasilkan nilai boolean)
        boolean memenuhiMinBelanja = subtotal >= MIN_BELANJA_BONUS;
        boolean layakVoucherEksklusif = memenuhiMinBelanja && statusMember;
        boolean dapatPoinReguler = memenuhiMinBelanja || statusMember;
        boolean bukanMember = !statusMember;

        // 4. Menampilkan keluaran terformat rapi dengan System.out.printf()
        System.out.println("\n-------------------------------------------------------");
        System.out.println("              RINGKASAN TRANSAKSI DIGITAL              ");
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-24s : #%05d%n", "Nomor Transaksi", idTransaksi);
        System.out.printf("%-24s : %s%n", "Pelanggan", namaPelanggan);
        System.out.printf("%-24s : %s%n", "Status Member", statusMember);
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-22s %5s %12s %13s%n", "Nama Barang", "Qty", "Harga (Rp)", "Subtotal (Rp)");
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-22s %5d %,12.2f %,13.2f%n",
                namaBarang, jumlahBeli, hargaSatuan, subtotal);
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-39s Rp %,12.2f%n", "PPN (11%)", ppn);
        System.out.printf("%-39s Rp %,12.2f%n", "TOTAL BAYAR", totalBayar);
        System.out.println("-------------------------------------------------------");
        System.out.printf("Pengemasan (isi 6/dus)   : %d dus penuh, sisa %d unit%n",
                jumlahDusPenuh, sisaUnitEceran);
        System.out.printf("Subtotal >= Rp 100.000   : %b%n", memenuhiMinBelanja);
        System.out.printf("Layak Voucher Eksklusif  : %b (subtotal >= 100rb && member)%n", layakVoucherEksklusif);
        System.out.printf("Dapat Poin Reguler       : %b (subtotal >= 100rb || member)%n", dapatPoinReguler);
        System.out.printf("Perlu Tawaran Daftar     : %b (!member)%n", bukanMember);
        System.out.println("=======================================================");

        input.close();
    }
}
