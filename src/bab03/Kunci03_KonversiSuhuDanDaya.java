package bab03;

/**
 * Kunci Jawaban Tugas 1 Bab 3: Konversi Suhu Presisi & Estimasi Konsumsi Daya Listrik.
 * Menguji pemilihan tipe data primitif yang tepat, konstanta final, dan explicit casting
 * untuk menghindari kesalahan pembagian bulat (int / int) seperti 9/5 atau 4/5.
 */
public class Kunci03_KonversiSuhuDanDaya {

    public static void main(String[] args) {
        // Konstanta konversi dan tarif listrik rumah tangga (R1 1300 VA)
        final double OFFSET_KELVIN = 273.15;
        final double TARIF_PER_KWH = 1444.70;
        final int HARI_PER_BULAN = 30;
        final double WATT_PER_KW = 1000.0;

        // Data uji suhu (int) dan perangkat elektronik
        int suhuCelcius = 32;
        short dayaPerangkatWatt = 750;       // mis. AC inverter 0.75 PK
        byte jamPemakaianPerHari = 8;
        char kodeGolongan = 'R';
        boolean modeHematAktif = false;

        // Konversi suhu menggunakan explicit casting agar pembagian tidak menjadi 1 atau 0
        double suhuFahrenheit = ((double) 9 / 5) * suhuCelcius + 32;
        double suhuReamur = ((double) 4 / 5) * suhuCelcius;
        double suhuKelvin = suhuCelcius + OFFSET_KELVIN;

        // Perhitungan energi dan biaya bulanan
        double energiHarianKWh = ((double) dayaPerangkatWatt * jamPemakaianPerHari) / WATT_PER_KW;
        double energiBulananKWh = energiHarianKWh * HARI_PER_BULAN;
        double estimasiBiayaBulanan = energiBulananKWh * TARIF_PER_KWH;
        int estimasiBiayaBulat = (int) estimasiBiayaBulanan;

        // Output terstruktur
        System.out.println("======================================================");
        System.out.println("   KONVERSI SUHU & ESTIMASI KONSUMSI DAYA LISTRIK");
        System.out.println("======================================================");
        System.out.println("[1] HASIL KONVERSI SUHU");
        System.out.println("Celcius         : " + suhuCelcius + " C");
        System.out.println("Fahrenheit      : " + suhuFahrenheit + " F");
        System.out.println("Reamur          : " + suhuReamur + " R");
        System.out.println("Kelvin          : " + suhuKelvin + " K");
        System.out.println("------------------------------------------------------");
        System.out.println("[2] ESTIMASI KONSUMSI DAYA PERANGKAT");
        System.out.println("Golongan / Hemat: '" + kodeGolongan + "' / " + modeHematAktif);
        System.out.println("Daya Perangkat  : " + dayaPerangkatWatt + " Watt");
        System.out.println("Pemakaian       : " + jamPemakaianPerHari + " jam/hari (" + HARI_PER_BULAN + " hari)");
        System.out.println("Energi Harian   : " + energiHarianKWh + " kWh");
        System.out.println("Energi Bulanan  : " + energiBulananKWh + " kWh");
        System.out.println("Biaya Exact     : Rp " + estimasiBiayaBulanan);
        System.out.println("Biaya Bulat     : Rp " + estimasiBiayaBulat);
        System.out.println("======================================================");
    }
}
