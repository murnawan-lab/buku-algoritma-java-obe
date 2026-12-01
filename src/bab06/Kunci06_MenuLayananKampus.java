package bab06;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 6: Portal Menu Layanan Akademik & Kemahasiswaan.
 * Menerapkan Enhanced switch (->) untuk pemilihan layanan berbasis angka,
 * switch berbasis karakter untuk tingkat urgensi, dan operator ternary
 * untuk menentukan prioritas serta pembebasan biaya administrasi.
 */
public class Kunci06_MenuLayananKampus {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("============================================================");
        System.out.println("        PORTAL LAYANAN AKADEMIK & KEMAHASISWAAN KAMPUS      ");
        System.out.println("============================================================");
        System.out.println("Menu Layanan Digital:");
        System.out.println("  1. Legalisir Transkrip Nilai");
        System.out.println("  2. Surat Keterangan Aktif Kuliah");
        System.out.println("  3. Peminjaman Ruang Laboratorium");
        System.out.println("  4. Reset Kata Sandi Akun SSO");
        System.out.println("  5. Pendaftaran Yudisium & Wisuda");
        System.out.println("------------------------------------------------------------");

        System.out.print("Nama Mahasiswa                        : ");
        String namaMahasiswa = input.nextLine();

        System.out.print("NIM                                   : ");
        String nim = input.nextLine();

        System.out.print("Pilih Nomor Layanan (1-5)             : ");
        int kodeLayanan = input.nextInt();

        System.out.print("Tingkat Urgensi (R=Reguler, E=Ekspres): ");
        char kodeUrgensi = Character.toUpperCase(input.next().charAt(0));

        System.out.print("Mahasiswa Tingkat Akhir? (true/false) : ");
        boolean tingkatAkhir = input.nextBoolean();

        // Enhanced switch untuk menentukan nama layanan
        String namaLayanan = switch (kodeLayanan) {
            case 1 -> "Legalisir Transkrip Nilai";
            case 2 -> "Surat Keterangan Aktif Kuliah";
            case 3 -> "Peminjaman Ruang Laboratorium";
            case 4 -> "Reset Kata Sandi Akun SSO";
            case 5 -> "Pendaftaran Yudisium & Wisuda";
            default -> "INVALID";
        };

        if (namaLayanan.equals("INVALID")) {
            System.out.println("\n[ERROR] Nomor layanan tidak valid! Masukkan angka 1 sampai 5.");
            input.close();
            return;
        }

        // Enhanced switch untuk menentukan biaya dasar administrasi dan estimasi hari
        double biayaDasar = switch (kodeLayanan) {
            case 1 -> 25000.0;
            case 2, 3, 4 -> 0.0;
            case 5 -> 150000.0;
            default -> 0.0;
        };

        int estimasiHariReguler = switch (kodeLayanan) {
            case 1 -> 3;
            case 2, 3 -> 2;
            case 4 -> 1;
            case 5 -> 5;
            default -> 0;
        };

        // Validasi & pemrosesan kode urgensi dengan switch-case klasik
        String labelUrgensi;
        double biayaEkspres;
        int estimasiAkhirHari;

        switch (kodeUrgensi) {
            case 'R':
                labelUrgensi = "Reguler";
                biayaEkspres = 0.0;
                estimasiAkhirHari = estimasiHariReguler;
                break;
            case 'E':
                labelUrgensi = "Ekspres (Prioritas)";
                biayaEkspres = (kodeLayanan == 4) ? 0.0 : 15000.0;
                estimasiAkhirHari = (estimasiHariReguler > 1) ? (estimasiHariReguler - 1) : 1;
                break;
            default:
                System.out.println("\n[ERROR] Kode urgensi '" + kodeUrgensi + "' tidak valid! Gunakan R atau E.");
                input.close();
                return;
        }

        // Operator ternary untuk keringanan biaya ekspres mahasiswa tingkat akhir & label loket
        double potonganTingkatAkhir = (tingkatAkhir && biayaEkspres > 0.0) ? biayaEkspres : 0.0;
        double totalBiaya = biayaDasar + biayaEkspres - potonganTingkatAkhir;
        String loketTujuan = (kodeLayanan == 4) ? "Unit TI / Helpdesk SSO" : "Loket Terpadu BAAK";
        String statusBiaya = (totalBiaya == 0.0) ? "GRATIS (BEBAS BIAYA)" : String.format("Rp %,.2f", totalBiaya);

        // Output Tiket Permohonan Layanan
        System.out.println("\n------------------------------------------------------------");
        System.out.println("              TIKET PERMOHONAN LAYANAN KAMPUS               ");
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-24s : %s (%s)%n", "Pemohon", namaMahasiswa, nim);
        System.out.printf("%-24s : %s%n", "Jenis Layanan", namaLayanan);
        System.out.printf("%-24s : %s%n", "Unit Penanganan", loketTujuan);
        System.out.printf("%-24s : %s%n", "Tingkat Urgensi", labelUrgensi);
        System.out.printf("%-24s : %d hari kerja%n", "Estimasi Selesai", estimasiAkhirHari);
        System.out.printf("%-24s : %s%n", "Status Tingkat Akhir", tingkatAkhir ? "Ya (Prioritas Ekspres)" : "Tidak");
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-36s Rp %,14.2f%n", "Biaya Administrasi Dasar", biayaDasar);
        System.out.printf("%-36s Rp %,14.2f%n", "Biaya Layanan Ekspres", biayaEkspres);
        System.out.printf("%-36s Rp %,14.2f%n", "Subsidi Mahasiswa Akhir", -potonganTingkatAkhir);
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-24s : %s%n", "TOTAL BIAYA", statusBiaya);
        System.out.println("============================================================");

        input.close();
    }
}
