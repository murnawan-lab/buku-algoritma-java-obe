package bab04;

import java.util.Scanner;

/**
 * Kunci Jawaban Tugas 1 Bab 4: Kalkulator BMI & Struk Kasir Klinik Kesehatan.
 * Menghitung Indeks Massa Tubuh (BMI), mengevaluasi rentang normal dengan
 * operator logika, serta menghitung total tagihan pemeriksaan dan kembalian.
 */
public class Kunci04_KalkulatorBMIKasir {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final double BIAYA_ADMIN_KLINIK = 15000.0;
        final double DISKON_MEMBER_PERSEN = 0.10;
        final double TARIF_PPN = 0.11;

        System.out.println("========================================================");
        System.out.println("     KALKULATOR BMI & KASIR KLINIK KESEHATAN KAMPUS     ");
        System.out.println("========================================================");

        System.out.print("Masukkan Nomor Antrean (int)       : ");
        int nomorAntrean = input.nextInt();
        input.nextLine(); // Membersihkan sisa newline di buffer

        System.out.print("Masukkan Nama Pasien               : ");
        String namaPasien = input.nextLine();

        System.out.print("Masukkan Berat Badan (kg)          : ");
        double beratKg = input.nextDouble();

        System.out.print("Masukkan Tinggi Badan (cm)         : ");
        double tinggiCm = input.nextDouble();

        System.out.print("Biaya Paket Vitamin/Suplemen (Rp)  : ");
        double biayaVitamin = input.nextDouble();

        System.out.print("Uang Tunai Dibayarkan (Rp)         : ");
        double uangTunai = input.nextDouble();

        // Konversi tinggi dari cm ke meter dan hitung BMI = berat / (tinggi^2)
        double tinggiMeter = tinggiCm / 100.0;
        double bmi = beratKg / (tinggiMeter * tinggiMeter);

        // Evaluasi kategori BMI memakai operator relasional dan logika
        boolean bmiNormal = (bmi >= 18.5) && (bmi < 25.0);
        boolean perluKonsultasiGizi = (bmi < 18.5) || (bmi >= 25.0);

        // Perhitungan kasir klinik (diskon 10% pada paket vitamin + admin + PPN 11%)
        double diskonVitamin = biayaVitamin * DISKON_MEMBER_PERSEN;
        double dasarTagihan = (biayaVitamin - diskonVitamin) + BIAYA_ADMIN_KLINIK;
        double ppn = dasarTagihan * TARIF_PPN;
        double totalTagihan = dasarTagihan + ppn;
        double uangKembalian = uangTunai - totalTagihan;
        boolean pembayaranLunas = uangTunai >= totalTagihan;

        // Output rapi menggunakan printf
        System.out.println("\n--------------------------------------------------------");
        System.out.println("          RINGKASAN HASIL BMI & STRUK KLINIK            ");
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-24s : A-%03d%n", "Nomor Antrean", nomorAntrean);
        System.out.printf("%-24s : %s%n", "Nama Pasien", namaPasien);
        System.out.printf("%-24s : %.1f kg / %.2f m%n", "Berat / Tinggi", beratKg, tinggiMeter);
        System.out.printf("%-24s : %.2f kg/m2%n", "Indeks Massa Tubuh (BMI)", bmi);
        System.out.printf("%-24s : %b (18.5 <= BMI < 25.0)%n", "Status BMI Normal", bmiNormal);
        System.out.printf("%-24s : %b%n", "Saran Konsultasi Gizi", perluKonsultasiGizi);
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-36s Rp %,14.2f%n", "Biaya Paket Vitamin", biayaVitamin);
        System.out.printf("%-36s Rp %,14.2f%n", "Diskon Kampus (10%)", -diskonVitamin);
        System.out.printf("%-36s Rp %,14.2f%n", "Biaya Administrasi Klinik", BIAYA_ADMIN_KLINIK);
        System.out.printf("%-36s Rp %,14.2f%n", "PPN (11%)", ppn);
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-36s Rp %,14.2f%n", "TOTAL TAGIHAN", totalTagihan);
        System.out.printf("%-36s Rp %,14.2f%n", "Uang Tunai", uangTunai);
        System.out.printf("%-36s Rp %,14.2f%n", "Uang Kembalian", uangKembalian);
        System.out.printf("%-36s : %b%n", "Status Pembayaran Lunas", pembayaranLunas);
        System.out.println("========================================================");

        input.close();
    }
}
