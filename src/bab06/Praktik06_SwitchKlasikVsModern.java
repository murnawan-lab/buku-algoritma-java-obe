package bab06;

import java.util.Scanner;

/**
 * Praktik Terbimbing 6.1: Perbandingan switch-case Klasik vs Enhanced switch (->)
 * dan Operator Ternary pada Layanan Paket Data Seluler.
 */
public class Praktik06_SwitchKlasikVsModern {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("============================================================");
        System.out.println("  PRAKTIK 6.1: SWITCH KLASIK vs ENHANCED SWITCH & TERNARY   ");
        System.out.println("============================================================");
        System.out.println("Daftar Paket Data Internet:");
        System.out.println("  1. Paket Harian 3 GB    (Rp  12.000)");
        System.out.println("  2. Paket Mingguan 15 GB (Rp  35.000)");
        System.out.println("  3. Paket Bulanan 50 GB  (Rp  85.000)");
        System.out.println("  4. Paket Unlimited Pro  (Rp 150.000)");
        System.out.println("------------------------------------------------------------");

        System.out.print("Pilih Nomor Paket (1-4)                : ");
        int pilihanPaket = input.nextInt();
        input.nextLine(); // Bersihkan buffer newline

        System.out.print("Masukkan Kode Promo (HMT/PRO/MAX/NONE) : ");
        String kodePromo = input.nextLine().trim().toUpperCase();

        System.out.print("Aktifkan Auto-Renewal? (true/false)    : ");
        boolean autoRenewal = input.nextBoolean();

        // 1. PENDEKATAN KLASIK: switch-case dengan break dan default
        String namaPaket;
        double hargaDasar;
        boolean paketValid = true;

        switch (pilihanPaket) {
            case 1:
                namaPaket = "Paket Harian 3 GB";
                hargaDasar = 12000.0;
                break;
            case 2:
                namaPaket = "Paket Mingguan 15 GB";
                hargaDasar = 35000.0;
                break;
            case 3:
                namaPaket = "Paket Bulanan 50 GB";
                hargaDasar = 85000.0;
                break;
            case 4:
                namaPaket = "Paket Unlimited Pro";
                hargaDasar = 150000.0;
                break;
            default:
                namaPaket = "Pilihan Tidak Valid";
                hargaDasar = 0.0;
                paketValid = false;
                break;
        }

        if (!paketValid) {
            System.out.println("\n[ERROR] Nomor paket harus antara 1 sampai 4.");
            input.close();
            return;
        }

        // 2. PENDEKATAN MODERN (Java 14+): Enhanced switch expression dengan panah (->)
        // Tanpa break, tanpa risiko fall-through, dan langsung mengembalikan nilai!
        double persenDiskon = switch (kodePromo) {
            case "HMT", "HEMAT" -> 0.05;
            case "PRO", "KAMPUS" -> 0.10;
            case "MAX", "SUPER" -> 0.15;
            case "NONE", "-" -> 0.0;
            default -> {
                System.out.println("[INFO] Kode promo '" + kodePromo + "' tidak dikenali; diskon 0%.");
                yield 0.0;
            }
        };

        String keteranganPromo = switch (kodePromo) {
            case "HMT", "HEMAT" -> "Promo Hemat 5%";
            case "PRO", "KAMPUS" -> "Promo Mahasiswa/Pro 10%";
            case "MAX", "SUPER" -> "Promo Super Max 15%";
            default -> "Tanpa Promo";
        };

        // 3. OPERATOR TERNARY (? :): ringkas untuk pilihan biner berbasis nilai
        double potonganPromo = hargaDasar * persenDiskon;
        double bonusAutoRenew = autoRenewal ? 2500.0 : 0.0;
        double totalBayar = hargaDasar - potonganPromo - bonusAutoRenew;
        if (totalBayar < 0.0) {
            totalBayar = 0.0;
        }

        String statusPerpanjangan = autoRenewal ? "AKTIF (Potongan Rp 2.500)" : "TIDAK AKTIF";
        String bonusKuotaMalam = (hargaDasar >= 85000.0) ? "Gratis 5 GB (00.00-06.00)" : "Tidak Tersedia";

        // Output terformat rapi
        System.out.println("\n------------------------------------------------------------");
        System.out.println("              RINGKASAN AKTIVASI PAKET DATA                 ");
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-26s : %s%n", "Paket Dipilih", namaPaket);
        System.out.printf("%-26s : %s%n", "Promo Diterapkan", keteranganPromo);
        System.out.printf("%-26s : %s%n", "Auto-Renewal", statusPerpanjangan);
        System.out.printf("%-26s : %s%n", "Bonus Kuota Malam", bonusKuotaMalam);
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-38s Rp %,14.2f%n", "Harga Dasar Paket", hargaDasar);
        System.out.printf("%-38s Rp %,14.2f%n", "Potongan Promo", -potonganPromo);
        System.out.printf("%-38s Rp %,14.2f%n", "Potongan Auto-Renewal", -bonusAutoRenew);
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-38s Rp %,14.2f%n", "TOTAL YANG HARUS DIBAYAR", totalBayar);
        System.out.println("============================================================");

        input.close();
    }
}
