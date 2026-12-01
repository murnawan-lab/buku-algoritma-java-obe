package bab01;

/**
 * Kunci Jawaban Tugas 1 Bab 1: Kartu Rencana Studi (KRS) Ringkas Mahasiswa.
 * Memanfaatkan println(), escape sequences (\t, \n, \"), dan Text Blocks.
 */
public class Kunci01_StrukJadwalMahasiswa {

    public static void main(String[] args) {
        // Bagian header menggunakan Text Block
        System.out.println("""
                +====================================================+
                |          KARTU RENCANA STUDI (KRS) RINGKAS         |
                |            SEMESTER GANJIL - TAHUN 2026            |
                +====================================================+""");

        // Identitas mahasiswa dengan escape sequence \t dan \n
        System.out.println("Nama Mahasiswa\t: Bagas Pratama Wijaya");
        System.out.println("Nomor Induk\t: 2026101089");
        System.out.println("Dosen Wali\t: Dr. Hendra Kusuma, M.Kom.\n");

        // Tabel mata kuliah dengan tabulasi konsisten
        System.out.println("Kode\tSKS\tHari\t\tMata Kuliah");
        System.out.println("------------------------------------------------------");
        System.out.println("IF101\t3\tSenin\t\tAlgoritma dan Pemrograman");
        System.out.println("IF102\t3\tSelasa\t\tLogika Informatika");
        System.out.println("IF103\t2\tRabu\t\tArsitektur Komputer");
        System.out.println("IF104\t3\tKamis\t\tKalkulus Dasar");
        System.out.println("------------------------------------------------------");
        System.out.println("Total Beban SKS\t: 11 SKS (Sampel 4 Mata Kuliah)");
        System.out.println("Pesan Sistem\t: \"KRS disetujui secara digital.\"");

        // Footer menggunakan Text Block
        System.out.println("""
                +====================================================+
                |  Simpan bukti ini sebagai panduan jadwal mingguan  |
                +====================================================+""");
    }
}
