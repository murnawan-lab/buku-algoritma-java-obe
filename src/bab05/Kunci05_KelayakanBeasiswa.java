package bab05;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 5: Sistem Evaluasi Kelayakan Beasiswa Kampus.
 * Menerapkan validasi kasus batas (edge cases), if-else if-else, dan nested if
 * untuk menentukan kelayakan dan persentase potongan UKT mahasiswa.
 */
public class Kunci05_KelayakanBeasiswa {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("============================================================");
        System.out.println("      SISTEM SELEKSI KELAYAKAN BEASISWA PRESTASI KAMPUS     ");
        System.out.println("============================================================");

        System.out.print("Nama Mahasiswa                      : ");
        String namaMahasiswa = input.nextLine();

        System.out.print("Indeks Prestasi Kumulatif (0.0-4.0) : ");
        double ipk = input.nextDouble();

        System.out.print("Penghasilan Orang Tua / Bulan (Rp)  : ");
        double penghasilanOrtu = input.nextDouble();

        System.out.print("Jumlah Sertifikat Prestasi Nasional : ");
        int jumlahPrestasi = input.nextInt();

        System.out.print("Aktif Organisasi Kampus? (true/false): ");
        boolean aktifOrganisasi = input.nextBoolean();

        // Validasi kasus batas (edge-case)
        if (ipk < 0.0 || ipk > 4.0) {
            System.out.println("\n[ERROR] IPK tidak valid! Harus berada pada rentang 0.00 s.d. 4.00.");
            input.close();
            return;
        }
        if (penghasilanOrtu < 0.0 || jumlahPrestasi < 0) {
            System.out.println("\n[ERROR] Penghasilan dan jumlah prestasi tidak boleh bernilai negatif.");
            input.close();
            return;
        }

        // Seleksi bertingkat dan bersarang (nested if)
        String statusKelayakan;
        String kategoriBeasiswa;
        int persenPotonganUkt;
        String catatanSeleksi;

        if (ipk >= 3.75) {
            statusKelayakan = "LAYAK";
            if (penghasilanOrtu <= 4000000.0 || jumlahPrestasi >= 2) {
                kategoriBeasiswa = "Beasiswa Penuh Unggulan";
                persenPotonganUkt = 100;
                catatanSeleksi = "Memenuhi IPK sangat tinggi dan syarat ekonomi/prestasi nasional.";
            } else {
                kategoriBeasiswa = "Beasiswa Prestasi Utama";
                persenPotonganUkt = 75;
                catatanSeleksi = "Memenuhi IPK sangat tinggi (>= 3.75).";
            }
        } else if (ipk >= 3.50) {
            statusKelayakan = "LAYAK";
            if (penghasilanOrtu <= 5000000.0 && aktifOrganisasi) {
                kategoriBeasiswa = "Beasiswa Parsial Aktivis";
                persenPotonganUkt = 50;
                catatanSeleksi = "Memenuhi IPK baik, kriteria ekonomi, dan keaktifan organisasi.";
            } else {
                kategoriBeasiswa = "Beasiswa Apresiasi Akademik";
                persenPotonganUkt = 25;
                catatanSeleksi = "Memenuhi ambang IPK >= 3.50.";
            }
        } else if (ipk >= 3.00) {
            if (penghasilanOrtu <= 3000000.0 && (aktifOrganisasi || jumlahPrestasi >= 1)) {
                statusKelayakan = "LAYAK";
                kategoriBeasiswa = "Beasiswa Bantuan UKT";
                persenPotonganUkt = 25;
                catatanSeleksi = "Prioritas bantuan ekonomi dengan rekam keaktifan/prestasi.";
            } else {
                statusKelayakan = "DAFTAR TUNGGU";
                kategoriBeasiswa = "Belum Mendapat Kuota";
                persenPotonganUkt = 0;
                catatanSeleksi = "IPK memenuhi batas minimum (3.00), namun belum memenuhi kriteria prioritas.";
            }
        } else {
            statusKelayakan = "TIDAK LAYAK";
            kategoriBeasiswa = "Tidak Memenuhi Syarat";
            persenPotonganUkt = 0;
            catatanSeleksi = "IPK berada di bawah batas minimum seleksi (3.00).";
        }

        // Menampilkan keputusan seleksi
        System.out.println("\n------------------------------------------------------------");
        System.out.println("              KEPUTUSAN SELEKSI BEASISWA                    ");
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-24s : %s%n", "Nama Mahasiswa", namaMahasiswa);
        System.out.printf("%-24s : %.2f%n", "IPK", ipk);
        System.out.printf("%-24s : Rp %,.2f%n", "Penghasilan Orang Tua", penghasilanOrtu);
        System.out.printf("%-24s : %d sertifikat%n", "Prestasi Nasional", jumlahPrestasi);
        System.out.printf("%-24s : %b%n", "Aktif Organisasi", aktifOrganisasi);
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-24s : %s%n", "Status Kelayakan", statusKelayakan);
        System.out.printf("%-24s : %s%n", "Kategori Beasiswa", kategoriBeasiswa);
        System.out.printf("%-24s : %d%%%n", "Potongan UKT", persenPotonganUkt);
        System.out.printf("%-24s : %s%n", "Catatan Seleksi", catatanSeleksi);
        System.out.println("============================================================");

        input.close();
    }
}
