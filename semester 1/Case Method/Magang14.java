
import java.util.Scanner;

public class Magang14 {

    static String[][] data = new String[100][6];

    static int total = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int menu;

        do {
            tampilMenu();
            menu = inputAngka("Pilih menu (1-5): ");

            switch (menu) {
                case 1:
                    tambahData();
                    break;
                case 2:
                    tampilSemuaData();
                    break;
                case 3:
                    cariBerdasarkanProdi();
                    break;
                case 4:
                    hitungStatusMagang();
                    break;
                case 5:
                    System.out.println("Keluar");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (menu != 5);
    }

    static void tampilMenu() {
        System.out.println("\n=== Sistem Pendaftaran Magang Mahasiswa ===");
        System.out.println("1. Tambah Data Magang");
        System.out.println("2. Tampilkan Semua Pendaftar Magang");
        System.out.println("3. Cari Pendaftar berdasarkan Program Studi");
        System.out.println("4. Hitung Jumlah Pendaftar untuk Setiap Status");
        System.out.println("5. Keluar");
    }

    static int inputAngka(String pesan) {
        System.out.print(pesan);
        while (!sc.hasNextInt()) {
            System.out.print("Masukkan angka: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static void tambahData() {
        sc.nextLine(); // buang enter

        System.out.print("Nama Mahasiswa: ");
        data[total][0] = sc.nextLine();

        String nimInput;
        boolean duplikat;

        do {
            System.out.print("NIM: ");
            nimInput = sc.nextLine();
            duplikat = false;

            for (int i = 0; i < total; i++) {
                if (data[i][1].equals(nimInput)) {
                    duplikat = true;
                    System.out.println("NIM sudah terdaftar! Masukkan NIM lain.");
                    break;
                }
            }
        } while (duplikat);

        data[total][1] = nimInput;

        System.out.print("Program Studi: ");
        data[total][2] = sc.nextLine();

        System.out.print("Perusahaan Tujuan Magang: ");
        data[total][3] = sc.nextLine();

        // Validasi semester
        int semester;
        do {
            System.out.print("Semester pengambilan magang (6 atau 7): ");
            semester = inputAngka("");
        } while (semester != 6 && semester != 7);
        data[total][4] = String.valueOf(semester);
        sc.nextLine();

        // Validasi status magang
        String status;
        do {
            System.out.print("Status magang (Diterima/Menunggu/Ditolak): ");
            status = sc.nextLine();
        } while (!(status.equalsIgnoreCase("Diterima")
                || status.equalsIgnoreCase("Menunggu")
                || status.equalsIgnoreCase("Ditolak")));
        data[total][5] = status.substring(0, 1).toUpperCase() + status.substring(1).toLowerCase();

        total++;

        System.out.println("Data pendaftaran magang berhasil ditambahkan. Total pendaftar: " + total);
    }

    // ============================ FITUR 2: TAMPIL SEMUA DATA ==============================
    static void tampilSemuaData() {

        if (total == 0) {
            System.out.println("Belum ada pendaftar.");
            return;
        }

        System.out.println("\nNo  Nama\t\tNIM\t\tProdi\t\tPerusahaan\tSemester\tStatus");

        for (int i = 0; i < total; i++) {
            for (int j = 0; j < 6; j++) {
                // nested loop menampilkan kolom
            }

            System.out.printf("%-4d%-16s%-12s%-16s%-16s%-10s%-10s\n",
                    (i + 1),
                    data[i][0],
                    data[i][1],
                    data[i][2],
                    data[i][3],
                    data[i][4],
                    data[i][5]
            );
        }
    }

    // ============================ FITUR 3: CARI BERDASARKAN PRODI ==============================
    static void cariBerdasarkanProdi() {
        sc.nextLine();
        System.out.print("Masukkan Program Studi: ");
        String cari = sc.nextLine();

        System.out.println("\nNo  Nama\t\tNIM\t\tProdi\t\tPerusahaan\tSemester\tStatus");

        boolean ditemukan = false;

        for (int i = 0; i < total; i++) {
            if (data[i][2].equalsIgnoreCase(cari)) {
                ditemukan = true;
                System.out.printf("%-4d%-16s%-12s%-16s%-16s%-10s%-10s\n",
                        (i + 1),
                        data[i][0],
                        data[i][1],
                        data[i][2],
                        data[i][3],
                        data[i][4],
                        data[i][5]
                );
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada data dengan program studi tersebut.");
        }
    }

    static void hitungStatusMagang() {
        if (total == 0) {
            System.out.println("Belum ada pendaftar.");
            return;
        }

        int diterima = 0, menunggu = 0, ditolak = 0;

        for (int i = 0; i < total; i++) {
            if (data[i][5].equals("Diterima")) {
                diterima++;
            } else if (data[i][5].equals("Menunggu")) {
                menunggu++;
            } else if (data[i][5].equals("Ditolak")) {
                ditolak++;
            }
        }

        System.out.println("\nDiterima : " + diterima);
        System.out.println("Menunggu : " + menunggu);
        System.out.println("Ditolak  : " + ditolak);
        System.out.println("Total pendaftar: " + total);
    }
}
