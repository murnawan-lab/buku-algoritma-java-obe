package bab12;

import java.util.Scanner;

/**
 * Studi Kasus Terapan Bab 12:
 * Sistem Password Strength Checker, Validasi Format NIM/Email Kampus,
 * dan Generator Username Otomatis secara prosedural.
 */
public class Kasus12_PasswordDanValidasiNIM {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=======================================================");
        System.out.println("  VALIDASI AKUN KAMPUS & PASSWORD STRENGTH CHECKER");
        System.out.println("=======================================================");

        System.out.print("Masukkan Nama Lengkap : ");
        String namaLengkap = input.nextLine().trim();

        System.out.print("Masukkan NIM (10 digit): ");
        String nim = input.nextLine().trim();

        System.out.print("Masukkan Email Kampus : ");
        String email = input.nextLine().trim();

        System.out.print("Masukkan Kata Sandi   : ");
        String kataSandi = input.nextLine();

        boolean nimValid = validasiNIM(nim);
        boolean emailValid = validasiEmailKampus(email);
        int skorSandi = hitungSkorPassword(kataSandi);
        String kategoriSandi = klasifikasiPassword(skorSandi);

        System.out.println("\n================ HASIL PEMERIKSAAN ================");
        System.out.println("Nama Lengkap     : " + formatNamaRapi(namaLengkap));
        System.out.println("Status NIM       : " + (nimValid ? "VALID (10 digit numerik)" : "TIDAK VALID"));
        if (nimValid) {
            System.out.println("  -> Tahun Masuk : " + nim.substring(0, 4));
            System.out.println("  -> Kode Prodi  : " + nim.substring(4, 6));
            System.out.println("  -> Nomor Urut  : " + nim.substring(6));
        }

        System.out.println("Status Email     : " + (emailValid ? "VALID (domain .ac.id)" : "TIDAK VALID"));
        System.out.println("Skor Kata Sandi  : " + skorSandi + " / 5 (" + kategoriSandi + ")");
        cetakDetailPassword(kataSandi);

        if (nimValid && emailValid && skorSandi >= 4 && !namaLengkap.isEmpty()) {
            String username = buatUsername(namaLengkap, nim);
            System.out.println("\nStatus Pendaftaran : DISETUJUI");
            System.out.println("Username Otomatis  : " + username);
        } else {
            System.out.println("\nStatus Pendaftaran : PERLU PERBAIKAN");
            System.out.println("Pastikan NIM valid, email berakhiran .ac.id, dan skor sandi >= 4.");
        }
        System.out.println("===================================================");

        input.close();
    }

    /**
     * Memvalidasi NIM harus terdiri dari tepat 10 karakter angka.
     */
    public static boolean validasiNIM(String nim) {
        if (nim.length() != 10) {
            return false;
        }
        char[] karakter = nim.toCharArray();
        for (int i = 0; i < karakter.length; i++) {
            if (!Character.isDigit(karakter[i])) {
                return false;
            }
        }
        return true;
    }

    /**
     * Memvalidasi email kampus: tanpa spasi, mengandung tepat satu '@',
     * panjang bagian lokal minimal 3 karakter, dan diakhiri '.ac.id'.
     */
    public static boolean validasiEmailKampus(String email) {
        if (email.contains(" ")) {
            return false;
        }
        int posisiAt = email.indexOf('@');
        int posisiAtTerakhir = email.lastIndexOf('@');

        if (posisiAt < 3 || posisiAt != posisiAtTerakhir) {
            return false;
        }

        String domain = email.substring(posisiAt + 1).toLowerCase();
        return domain.endsWith(".ac.id") && domain.length() > ".ac.id".length();
    }

    /**
     * Menghitung skor kekuatan kata sandi (0..5) berdasarkan 5 kriteria.
     */
    public static int hitungSkorPassword(String sandi) {
        int skor = 0;
        if (sandi.length() >= 8) {
            skor++;
        }

        boolean adaHurufBesar = false;
        boolean adaHurufKecil = false;
        boolean adaAngka = false;
        boolean adaSimbol = false;

        char[] huruf = sandi.toCharArray();
        for (int i = 0; i < huruf.length; i++) {
            char c = huruf[i];
            if (Character.isUpperCase(c)) {
                adaHurufBesar = true;
            } else if (Character.isLowerCase(c)) {
                adaHurufKecil = true;
            } else if (Character.isDigit(c)) {
                adaAngka = true;
            } else if (!Character.isWhitespace(c)) {
                adaSimbol = true;
            }
        }

        if (adaHurufBesar) {
            skor++;
        }
        if (adaHurufKecil) {
            skor++;
        }
        if (adaAngka) {
            skor++;
        }
        if (adaSimbol) {
            skor++;
        }
        return skor;
    }

    public static String klasifikasiPassword(int skor) {
        if (skor >= 5) {
            return "SANGAT KUAT";
        } else if (skor == 4) {
            return "KUAT";
        } else if (skor == 3) {
            return "SEDANG";
        } else {
            return "LEMAH";
        }
    }

    public static void cetakDetailPassword(String sandi) {
        boolean panjangOk = sandi.length() >= 8;
        boolean adaBesar = false;
        boolean adaKecil = false;
        boolean adaAngka = false;
        boolean adaSimbol = false;

        for (int i = 0; i < sandi.length(); i++) {
            char c = sandi.charAt(i);
            if (Character.isUpperCase(c)) {
                adaBesar = true;
            } else if (Character.isLowerCase(c)) {
                adaKecil = true;
            } else if (Character.isDigit(c)) {
                adaAngka = true;
            } else if (!Character.isWhitespace(c)) {
                adaSimbol = true;
            }
        }

        System.out.println("  - Panjang >= 8 karakter : " + (panjangOk ? "OK" : "BELUM"));
        System.out.println("  - Ada huruf kapital     : " + (adaBesar ? "OK" : "BELUM"));
        System.out.println("  - Ada huruf kecil       : " + (adaKecil ? "OK" : "BELUM"));
        System.out.println("  - Ada angka (0-9)       : " + (adaAngka ? "OK" : "BELUM"));
        System.out.println("  - Ada simbol khusus     : " + (adaSimbol ? "OK" : "BELUM"));
    }

    /**
     * Membuat username kampus otomatis: namadepan.namabelakang + 3 digit akhir NIM.
     */
    public static String buatUsername(String namaLengkap, String nim) {
        String[] kata = namaLengkap.trim().toLowerCase().split("\\s+");
        String depan = bersihkanAlfanumerik(kata[0]);
        String belakang = (kata.length > 1) ? bersihkanAlfanumerik(kata[kata.length - 1]) : "mhs";
        String tigaDigitAkhir = nim.substring(nim.length() - 3);
        return depan + "." + belakang + tigaDigitAkhir;
    }

    public static String bersihkanAlfanumerik(String teks) {
        String hasil = "";
        for (int i = 0; i < teks.length(); i++) {
            char c = teks.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                hasil = hasil + c;
            }
        }
        return hasil;
    }

    public static String formatNamaRapi(String nama) {
        if (nama.isEmpty()) {
            return "-";
        }
        String[] kata = nama.trim().toLowerCase().split("\\s+");
        String hasil = "";
        for (int i = 0; i < kata.length; i++) {
            if (!kata[i].isEmpty()) {
                String kapital = Character.toUpperCase(kata[i].charAt(0)) + kata[i].substring(1);
                hasil = (i == 0) ? kapital : hasil + " " + kapital;
            }
        }
        return hasil;
    }
}
