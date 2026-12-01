package bab14;

import java.util.Scanner;

/**
 * Mini-Proyek Terpadu Bab 14:
 * Sistem Analitik, Pencarian, dan Pemeringkatan Data Akademik Berbasis Konsol
 * Mengintegrasikan menu do-while + Enhanced switch (->), method static,
 * array paralel, validasi String, Sorting paralel, Binary/Linear Search, dan statistik.
 */
public class Kasus14_MiniProyekAnalitikAkademik {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int KAPASITAS = 50;
        String[] daftarNim = new String[KAPASITAS];
        String[] daftarNama = new String[KAPASITAS];
        double[] daftarNilai = new double[KAPASITAS];

        // Memuat 5 data awal agar seluruh fitur analitik dapat langsung diuji
        int jumlahData = muatDataAwal(daftarNim, daftarNama, daftarNilai);
        int pilihan;

        System.out.println("===================================================================");
        System.out.println("     MINI-PROYEK TERPADU: SISTEM ANALITIK & PERINGKAT AKADEMIK");
        System.out.println("===================================================================");

        do {
            tampilkanMenu();
            System.out.print("Pilih menu (0-5): ");
            pilihan = input.nextInt();
            input.nextLine(); // Membersihkan buffer newline

            switch (pilihan) {
                case 1 -> jumlahData = tambahMahasiswa(input, daftarNim, daftarNama, daftarNilai, jumlahData);
                case 2 -> {
                    tampilkanTabelMahasiswa(daftarNim, daftarNama, daftarNilai, jumlahData, "DAFTAR NILAI MAHASISWA");
                    tampilkanStatistikKelas(daftarNim, daftarNama, daftarNilai, jumlahData);
                }
                case 3 -> {
                    urutkanPeringkatNilaiDesc(daftarNim, daftarNama, daftarNilai, jumlahData);
                    tampilkanTabelMahasiswa(daftarNim, daftarNama, daftarNilai, jumlahData,
                            "PERINGKAT MAHASISWA (NILAI TERTINGGI -> TERENDAH)");
                }
                case 4 -> {
                    urutkanBerdasarkanNimAsc(daftarNim, daftarNama, daftarNilai, jumlahData);
                    System.out.print("Masukkan NIM yang dicari (10 digit): ");
                    String cariNim = input.nextLine().trim();
                    int[] langkah = new int[1];
                    int idx = binarySearchNim(daftarNim, jumlahData, cariNim, langkah);
                    if (idx != -1) {
                        System.out.println("\n[DITEMUKAN] dalam " + langkah[0] + " langkah Binary Search:");
                        System.out.printf("  NIM   : %s%n  Nama  : %s%n  Nilai : %.2f (Huruf: %c, Status: %s)%n",
                                daftarNim[idx], daftarNama[idx], daftarNilai[idx],
                                konversiNilaiHuruf(daftarNilai[idx]),
                                (daftarNilai[idx] >= 60.0) ? "LULUS" : "TIDAK LULUS");
                    } else {
                        System.out.println("\n[TIDAK DITEMUKAN] NIM '" + cariNim
                                + "' tidak terdaftar (" + langkah[0] + " langkah).");
                    }
                }
                case 5 -> {
                    System.out.print("Masukkan kata kunci nama mahasiswa: ");
                    String kunci = input.nextLine().trim();
                    cariNamaLinear(daftarNim, daftarNama, daftarNilai, jumlahData, kunci);
                }
                case 0 -> System.out.println("Program selesai. Terima kasih telah menggunakan Sistem Analitik Akademik.");
                default -> System.out.println("Pilihan tidak valid. Silakan pilih angka 0 sampai 5.");
            }
        } while (pilihan != 0);

        input.close();
    }

    public static void tampilkanMenu() {
        System.out.println("\n-------------------------------------------------------------------");
        System.out.println("MENU UTAMA:");
        System.out.println("  1. Tambah Data Mahasiswa (Validasi NIM & Nilai)");
        System.out.println("  2. Tampilkan Daftar & Statistik Analitik Kelas");
        System.out.println("  3. Urutkan Peringkat Nilai Tertinggi (Selection Sort Desc)");
        System.out.println("  4. Cari Mahasiswa via NIM (Sort NIM + Binary Search)");
        System.out.println("  5. Cari Mahasiswa via Kata Kunci Nama (Linear Search)");
        System.out.println("  0. Keluar");
        System.out.println("-------------------------------------------------------------------");
    }

    public static int muatDataAwal(String[] nim, String[] nama, double[] nilai) {
        String[] nimAwal = {"2025010018", "2025010005", "2025010027", "2025010012", "2025010031"};
        String[] namaAwal = {"Nadia Kusuma", "Raka Pratama", "Siti Rahmawati", "Budi Santoso", "Dewi Anggraini"};
        double[] nilaiAwal = {88.5, 74.0, 93.0, 56.5, 81.0};

        for (int i = 0; i < nimAwal.length; i++) {
            nim[i] = nimAwal[i];
            nama[i] = namaAwal[i];
            nilai[i] = nilaiAwal[i];
        }
        return nimAwal.length;
    }

    public static int tambahMahasiswa(
            Scanner sc, String[] nim, String[] nama, double[] nilai, int jumlahData) {
        if (jumlahData >= nim.length) {
            System.out.println("Gagal: Kapasitas penyimpanan data sudah penuh.");
            return jumlahData;
        }

        System.out.print("Masukkan NIM (10 digit angka) : ");
        String nimBaru = sc.nextLine().trim();
        if (!validasiNim(nimBaru)) {
            System.out.println("Gagal: NIM harus tepat 10 karakter angka.");
            return jumlahData;
        }
        if (cariIndeksNimLinear(nim, jumlahData, nimBaru) != -1) {
            System.out.println("Gagal: NIM " + nimBaru + " sudah terdaftar.");
            return jumlahData;
        }

        System.out.print("Masukkan Nama Lengkap         : ");
        String namaBaru = sc.nextLine().trim();
        if (namaBaru.isEmpty()) {
            System.out.println("Gagal: Nama mahasiswa tidak boleh kosong.");
            return jumlahData;
        }

        System.out.print("Masukkan Nilai Akhir (0-100)  : ");
        double nilaiBaru = sc.nextDouble();
        sc.nextLine(); // Membersihkan newline
        if (nilaiBaru < 0.0 || nilaiBaru > 100.0) {
            System.out.println("Gagal: Nilai harus berada pada rentang 0 sampai 100.");
            return jumlahData;
        }

        nim[jumlahData] = nimBaru;
        nama[jumlahData] = namaBaru;
        nilai[jumlahData] = nilaiBaru;
        System.out.println("Berhasil: Data mahasiswa " + namaBaru + " (" + nimBaru + ") telah ditambahkan.");
        return jumlahData + 1;
    }

    public static boolean validasiNim(String nim) {
        if (nim.length() != 10) {
            return false;
        }
        for (int i = 0; i < nim.length(); i++) {
            if (!Character.isDigit(nim.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int cariIndeksNimLinear(String[] nim, int jumlahData, String target) {
        for (int i = 0; i < jumlahData; i++) {
            if (nim[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    public static char konversiNilaiHuruf(double nilai) {
        if (nilai >= 85.0) {
            return 'A';
        } else if (nilai >= 75.0) {
            return 'B';
        } else if (nilai >= 60.0) {
            return 'C';
        } else if (nilai >= 50.0) {
            return 'D';
        } else {
            return 'E';
        }
    }

    public static void tampilkanTabelMahasiswa(
            String[] nim, String[] nama, double[] nilai, int jumlahData, String judul) {
        System.out.println("\n" + judul);
        System.out.println("+----+------------+----------------------+--------+-------+--------------+");
        System.out.printf("| %-2s | %-10s | %-20s | %6s | %-5s | %-12s |%n",
                "No", "NIM", "NAMA MAHASISWA", "NILAI", "HURUF", "STATUS");
        System.out.println("+----+------------+----------------------+--------+-------+--------------+");
        for (int i = 0; i < jumlahData; i++) {
            char huruf = konversiNilaiHuruf(nilai[i]);
            String status = (nilai[i] >= 60.0) ? "LULUS" : "TIDAK LULUS";
            System.out.printf("| %2d | %-10s | %-20s | %6.2f |   %c   | %-12s |%n",
                    (i + 1), nim[i], nama[i], nilai[i], huruf, status);
        }
        System.out.println("+----+------------+----------------------+--------+-------+--------------+");
    }

    public static void tampilkanStatistikKelas(
            String[] nim, String[] nama, double[] nilai, int jumlahData) {
        if (jumlahData == 0) {
            System.out.println("Belum ada data untuk dianalisis.");
            return;
        }

        double total = 0.0;
        int idxMaks = 0;
        int idxMin = 0;
        int jumlahLulus = 0;
        int[] distribusi = new int[5]; // 0=A, 1=B, 2=C, 3=D, 4=E

        for (int i = 0; i < jumlahData; i++) {
            total += nilai[i];
            if (nilai[i] > nilai[idxMaks]) {
                idxMaks = i;
            }
            if (nilai[i] < nilai[idxMin]) {
                idxMin = i;
            }
            if (nilai[i] >= 60.0) {
                jumlahLulus++;
            }
            char h = konversiNilaiHuruf(nilai[i]);
            switch (h) {
                case 'A' -> distribusi[0]++;
                case 'B' -> distribusi[1]++;
                case 'C' -> distribusi[2]++;
                case 'D' -> distribusi[3]++;
                default -> distribusi[4]++;
            }
        }

        double rataRata = total / jumlahData;
        double persenLulus = (jumlahLulus * 100.0) / jumlahData;

        System.out.println("\n--- RINGKASAN ANALITIK KELAS ---");
        System.out.println("Jumlah Mahasiswa : " + jumlahData);
        System.out.printf("Rata-Rata Nilai  : %.2f%n", rataRata);
        System.out.printf("Nilai Tertinggi  : %.2f (%s - %s)%n",
                nilai[idxMaks], nama[idxMaks], nim[idxMaks]);
        System.out.printf("Nilai Terendah   : %.2f (%s - %s)%n",
                nilai[idxMin], nama[idxMin], nim[idxMin]);
        System.out.printf("Tingkat Kelulusan: %d/%d (%.1f%%)%n", jumlahLulus, jumlahData, persenLulus);

        System.out.println("Distribusi Huruf Mutu:");
        char[] label = {'A', 'B', 'C', 'D', 'E'};
        for (int i = 0; i < label.length; i++) {
            System.out.print("  " + label[i] + " (" + distribusi[i] + ") : ");
            for (int b = 0; b < distribusi[i]; b++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }

    /**
     * Selection Sort menurun berdasarkan nilai, menjaga sinkronisasi array paralel.
     */
    public static void urutkanPeringkatNilaiDesc(
            String[] nim, String[] nama, double[] nilai, int jumlahData) {
        for (int i = 0; i < jumlahData - 1; i++) {
            int idxMaks = i;
            for (int j = i + 1; j < jumlahData; j++) {
                if (nilai[j] > nilai[idxMaks]) {
                    idxMaks = j;
                }
            }
            if (idxMaks != i) {
                tukarDataParalel(nim, nama, nilai, i, idxMaks);
            }
        }
    }

    /**
     * Selection Sort menaik berdasarkan NIM sebagai prasyarat Binary Search.
     */
    public static void urutkanBerdasarkanNimAsc(
            String[] nim, String[] nama, double[] nilai, int jumlahData) {
        for (int i = 0; i < jumlahData - 1; i++) {
            int idxMin = i;
            for (int j = i + 1; j < jumlahData; j++) {
                if (nim[j].compareTo(nim[idxMin]) < 0) {
                    idxMin = j;
                }
            }
            if (idxMin != i) {
                tukarDataParalel(nim, nama, nilai, i, idxMin);
            }
        }
    }

    public static void tukarDataParalel(
            String[] nim, String[] nama, double[] nilai, int a, int b) {
        String tmpNim = nim[a];
        nim[a] = nim[b];
        nim[b] = tmpNim;

        String tmpNama = nama[a];
        nama[a] = nama[b];
        nama[b] = tmpNama;

        double tmpNilai = nilai[a];
        nilai[a] = nilai[b];
        nilai[b] = tmpNilai;
    }

    public static int binarySearchNim(String[] nim, int jumlahData, String target, int[] langkah) {
        langkah[0] = 0;
        int low = 0;
        int high = jumlahData - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            langkah[0]++;
            int cmp = nim[mid].compareTo(target);
            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void cariNamaLinear(
            String[] nim, String[] nama, double[] nilai, int jumlahData, String kunci) {
        String kunciKecil = kunci.toLowerCase();
        int cocok = 0;

        System.out.println("\nHasil Linear Search untuk kata kunci \"" + kunci + "\":");
        for (int i = 0; i < jumlahData; i++) {
            if (nama[i].toLowerCase().contains(kunciKecil)) {
                System.out.printf("  - [%s] %-20s | Nilai: %.2f (%c)%n",
                        nim[i], nama[i], nilai[i], konversiNilaiHuruf(nilai[i]));
                cocok++;
            }
        }
        if (cocok == 0) {
            System.out.println("  Tidak ditemukan mahasiswa dengan kata kunci tersebut.");
        }
    }
}
