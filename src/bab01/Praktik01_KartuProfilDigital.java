package bab01;

/**
 * Praktik Terbimbing 1.1: Kartu Profil Digital & Ringkasan Jadwal Kuliah.
 * Mendemonstrasikan println(), print(), escape sequences (\t, \n, \"),
 * dan fitur Java modern Text Blocks ("""...""") secara prosedural.
 */
public class Praktik01_KartuProfilDigital {

    public static void main(String[] args) {
        // 1. Menampilkan header menggunakan Text Block (Java 15+/21 LTS)
        System.out.println("""
                ======================================================
                      KARTU PROFIL DIGITAL MAHASISWA SEMESTER 1
                     Program Studi Teknik Informatika / Komputer
                ======================================================
                """);

        // 2. Menampilkan identitas menggunakan println() dan escape sequence \t
        System.out.println("Nama Lengkap\t: Nadia Putri Rahmawati");
        System.out.println("NIM\t\t: 2026101042");
        System.out.println("Angkatan\t: 2026");
        System.out.println("Fokus Belajar\t: Algoritma & Pemrograman Java LTS");
        System.out.println("Motto\t\t: \"Pahami logika dulu, tulis kode kemudian.\"\n");

        // 3. Menampilkan ringkasan jadwal kuliah menggunakan print() dan println()
        System.out.print("STATUS AKTIF\t: ");
        System.out.println("Terdaftar (Semester Ganjil)");
        System.out.println("------------------------------------------------------");
        System.out.println("Hari\t\tWaktu\t\tMata Kuliah");
        System.out.println("------------------------------------------------------");
        System.out.println("Senin\t\t08:00 - 10:30\tAlgoritma & Pemrograman");
        System.out.println("Selasa\t\t10:30 - 12:10\tMatematika Diskrit");
        System.out.println("Rabu\t\t13:00 - 15:30\tPraktikum Pemrograman Java");
        System.out.println("Kamis\t\t08:00 - 09:40\tPengantar Sistem Komputer");
        System.out.println("------------------------------------------------------");

        // 4. Penutup menggunakan Text Block
        System.out.println("""
                Catatan:
                  * Pastikan JDK 21 LTS & Apache NetBeans IDE aktif.
                  * Simpan setiap latihan dalam paket bab masing-masing.
                ======================================================""");
    }
}
