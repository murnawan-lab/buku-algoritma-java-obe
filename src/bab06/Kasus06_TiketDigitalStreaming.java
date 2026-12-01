package bab06;

import java.util.Scanner;

/**
 * Studi Kasus Terapan 6.1: Sistem Pemesanan Tiket Kereta/Konser Digital
 * dan Paket Langganan Streaming.
 * Memanfaatkan Enhanced switch (->) dengan yield, switch berbasis String/int,
 * serta operator ternary untuk menentukan promo, fasilitas, dan status e-ticket.
 */
public class Kasus06_TiketDigitalStreaming {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double BIAYA_PLATFORM = 5000.0;

        System.out.println("==============================================================");
        System.out.println("  PORTAL PEMESANAN TIKET DIGITAL & PAKET LANGGANAN STREAMING  ");
        System.out.println("==============================================================");
        System.out.println("Pilih Kategori Layanan:");
        System.out.println("  1. Tiket Kereta Ekspres Antar-Kota");
        System.out.println("  2. Tiket Konser Musik Digital");
        System.out.println("  3. Paket Langganan Streaming Video/Musik");
        System.out.println("--------------------------------------------------------------");

        System.out.print("Nama Pemesan                          : ");
        String namaPemesan = input.nextLine();

        System.out.print("Pilih Kategori Layanan (1/2/3)        : ");
        int kategoriLayanan = input.nextInt();
        input.nextLine(); // Bersihkan buffer newline

        System.out.print("Kode Kelas/Paket (REG/PREM/VIP)       : ");
        String kodePaket = input.nextLine().trim().toUpperCase();

        System.out.print("Jumlah Tiket / Durasi Bulan (>= 1)    : ");
        int jumlahUnit = input.nextInt();
        input.nextLine(); // Bersihkan buffer newline

        System.out.print("Kode Voucher (MAHASISWA/WEEKEND/NONE) : ");
        String kodeVoucher = input.nextLine().trim().toUpperCase();

        // Validasi dasar jumlah unit
        if (jumlahUnit <= 0) {
            System.out.println("\n[ERROR] Jumlah tiket atau durasi langganan minimal 1.");
            input.close();
            return;
        }

        // Enhanced switch untuk menentukan nama kategori dan satuan unit
        String namaKategori = switch (kategoriLayanan) {
            case 1 -> "Tiket Kereta Ekspres";
            case 2 -> "Tiket Konser Musik Digital";
            case 3 -> "Langganan Streaming Digital";
            default -> "INVALID";
        };

        if (namaKategori.equals("INVALID")) {
            System.out.println("\n[ERROR] Kategori layanan tidak valid! Pilih 1, 2, atau 3.");
            input.close();
            return;
        }

        String satuanUnit = (kategoriLayanan == 3) ? "bulan" : "tiket";

        // Enhanced switch bertingkat untuk menentukan harga satuan & fasilitas
        double hargaSatuan = switch (kategoriLayanan) {
            case 1 -> switch (kodePaket) {
                case "REG" -> 150000.0;
                case "PREM" -> 275000.0;
                case "VIP" -> 450000.0;
                default -> -1.0;
            };
            case 2 -> switch (kodePaket) {
                case "REG" -> 250000.0;
                case "PREM" -> 500000.0;
                case "VIP" -> 950000.0;
                default -> -1.0;
            };
            case 3 -> switch (kodePaket) {
                case "REG" -> 49000.0;
                case "PREM" -> 89000.0;
                case "VIP" -> 149000.0;
                default -> -1.0;
            };
            default -> -1.0;
        };

        if (hargaSatuan < 0.0) {
            System.out.println("\n[ERROR] Kode kelas/paket '" + kodePaket + "' tidak valid! Gunakan REG, PREM, atau VIP.");
            input.close();
            return;
        }

        String deskripsiFasilitas = switch (kodePaket) {
            case "REG" -> "Akses standar / kursi ekonomi / kualitas HD";
            case "PREM" -> "Prioritas antrean / kursi eksekutif / kualitas Full HD";
            case "VIP" -> "Akses lounge & merchandise / kualitas 4K UHD multi-perangkat";
            default -> "-";
        };

        // Enhanced switch untuk persentase diskon voucher
        double persenDiskon = switch (kodeVoucher) {
            case "MAHASISWA", "EDU" -> 0.15;
            case "WEEKEND", "PROMO10" -> 0.10;
            case "NONE", "-" -> 0.0;
            default -> {
                System.out.println("[INFO] Voucher '" + kodeVoucher + "' tidak terdaftar; harga normal diterapkan.");
                yield 0.0;
            }
        };

        double subtotal = hargaSatuan * jumlahUnit;
        double nominalDiskon = subtotal * persenDiskon;
        double totalTagihan = (subtotal - nominalDiskon) + BIAYA_PLATFORM;

        // Operator ternary untuk penentuan label status digital
        String statusPrioritas = kodePaket.equals("VIP") ? "PRIORITAS FAST-TRACK" : "STANDAR REGULER";
        String labelDiskon = (nominalDiskon > 0.0)
                ? String.format("HEMAT %.0f%% (%s)", persenDiskon * 100, kodeVoucher)
                : "HARGA NORMAL";
        String metodeKirim = (kategoriLayanan == 3)
                ? "Aktivasi Otomatis ke Akun Streaming"
                : "E-Ticket QR Code ke Email & Aplikasi";

        // Output Ringkasan Pemesanan
        System.out.println("\n==============================================================");
        System.out.println("              BUKTI PEMESANAN LAYANAN DIGITAL                 ");
        System.out.println("==============================================================");
        System.out.printf("%-24s : %s%n", "Nama Pemesan", namaPemesan);
        System.out.printf("%-24s : %s%n", "Kategori Layanan", namaKategori);
        System.out.printf("%-24s : %s (%s)%n", "Kelas / Paket", kodePaket, statusPrioritas);
        System.out.printf("%-24s : %s%n", "Fasilitas", deskripsiFasilitas);
        System.out.printf("%-24s : %d %s%n", "Kuantitas", jumlahUnit, satuanUnit);
        System.out.printf("%-24s : %s%n", "Status Promo", labelDiskon);
        System.out.printf("%-24s : %s%n", "Pengiriman Digital", metodeKirim);
        System.out.println("--------------------------------------------------------------");
        System.out.printf("%-40s Rp %,14.2f%n", "Harga Satuan", hargaSatuan);
        System.out.printf("%-40s Rp %,14.2f%n", "Subtotal", subtotal);
        System.out.printf("%-40s Rp %,14.2f%n", "Diskon Voucher", -nominalDiskon);
        System.out.printf("%-40s Rp %,14.2f%n", "Biaya Platform Digital", BIAYA_PLATFORM);
        System.out.println("--------------------------------------------------------------");
        System.out.printf("%-40s Rp %,14.2f%n", "TOTAL PEMBAYARAN", totalTagihan);
        System.out.println("==============================================================");

        input.close();
    }
}
