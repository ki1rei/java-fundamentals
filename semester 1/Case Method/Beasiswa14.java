
import java.util.Scanner;

public class Beasiswa14 {

    static String[][] data = new String[100][5];
    static int total = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int menu;
        do {
            tampilkanMenu();
            menu = inputAngka("Pilih menu (1-5): ");

            switch (menu) {
                case 1:
                    tambahData();
                    break;
                case 2:
                    tampilkanSemua();
                    break;
                case 3:
                    cariJenis();
                    break;
                case 4:
                    hitungRataIpk();
                    break;
                case 5:
                    System.out.println("Keluar...");
                    break;
                default:
                    System.out.println("Menu tidak valid!");
            }

        } while (menu != 5);
    }

    static void tampilkanMenu() {
        System.out.println("\n=== Sistem Pendaftaran Beasiswa ===");
        System.out.println("1. Tambah Data Pendaftar Beasiswa");
        System.out.println("2. Tampilkan Semua Pendaftar");
        System.out.println("3. Cari Pendaftar berdasarkan Jenis Beasiswa");
        System.out.println("4. Hitung Rata-rata IPK per Jenis Beasiswa");
        System.out.println("5. Keluar");
    }

    static void tambahData() {
        sc.nextLine();
        System.out.print("Nama Mahasiswa: ");
        String nama = sc.nextLine();

        String nim;
        while (true) {
            System.out.print("NIM: ");
            nim = sc.nextLine();

            boolean ada = false;
            for (int i = 0; i < total; i++) {
                if (data[i][1].equals(nim)) {
                    ada = true;
                    break;
                }
            }

            if (!ada) {
                break;
            } else {
                System.out.println("NIM sudah terdaftar! Masukkan NIM lain.");
            }
        }

        double ipk;
        while (true) {
            System.out.print("IPK terakhir: ");
            ipk = sc.nextDouble();
            if (ipk >= 0 && ipk <= 4.0) {
                break;
            }
            System.out.println("IPK harus 0.00 - 4.00!");
        }

        sc.nextLine();
        String jenis;
        while (true) {
            System.out.print("Jenis Beasiswa (Reguler/Unggulan/Riset): ");
            jenis = sc.nextLine();
            if (jenis.equalsIgnoreCase("Reguler")
                    || jenis.equalsIgnoreCase("Unggulan")
                    || jenis.equalsIgnoreCase("Riset")) {
                break;
            }
            System.out.println("Jenis salah! Hanya Reguler, Unggulan, atau Riset.");
        }

        int penghasilan;
        while (true) {
            System.out.print("Penghasilan orang tua (maksimal 2000000): ");
            penghasilan = sc.nextInt();
            if (penghasilan <= 2000000) {
                break;
            }
            System.out.println("Pendaftaran dibatalkan karena penghasilan melebihi batas maksimal.");
            return;
        }

        data[total][0] = nama;
        data[total][1] = nim;
        data[total][2] = String.valueOf(ipk);
        data[total][3] = jenis;
        data[total][4] = String.valueOf(penghasilan);
        total++;

        System.out.println("Pendaftar berhasil disimpan. Total pendaftar: " + total);
    }

    static void tampilkanSemua() {
        if (total == 0) {
            System.out.println("Belum ada pendaftar.");
            return;
        }
        System.out.println("\n=== Daftar Semua Pendaftar ===");
        System.out.println("No\tNama\tNIM\tIPK\tJenis\tPenghasilan");

        for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + "\t" + data[i][0] + "\t" + data[i][1] + "\t"
                    + data[i][2] + "\t" + data[i][3] + "\t" + data[i][4]);
        }
    }

    static void cariJenis() {
        if (total == 0) {
            System.out.println("Belum ada pendaftar.");
            return;
        }

        sc.nextLine();
        System.out.print("Cari jenis beasiswa (Reguler/Unggulan/Riset): ");
        String cari = sc.nextLine();

        System.out.println("\nHasil Pencarian:");
        boolean ditemukan = false;

        System.out.println("Nama\tNIM\tIPK\tJenis\tPenghasilan");
        for (int i = 0; i < total; i++) {
            if (data[i][3].equalsIgnoreCase(cari)) {
                System.out.println(data[i][0] + "\t" + data[i][1] + "\t"
                        + data[i][2] + "\t" + data[i][3] + "\t" + data[i][4]);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada pendaftar dengan jenis tersebut.");
        }
    }

    static void hitungRataIpk() {
        if (total == 0) {
            System.out.println("Belum ada pendaftar.");
            return;
        }

        String[] beasiswa = {"Reguler", "Unggulan", "Riset"};

        for (int j = 0; j < beasiswa.length; j++) {
            double sum = 0;
            int count = 0;
            for (int i = 0; i < total; i++) {
                if (data[i][3].equalsIgnoreCase(beasiswa[j])) {
                    sum += Double.parseDouble(data[i][2]);
                    count++;
                }
            }
            if (count > 0) {
                System.out.printf("%s : rata-rata IPK = %.2f\n", beasiswa[j], (sum / count));
            } else {
                System.out.printf("%s : tidak ada pendaftar.\n", beasiswa[j]);
            }
        }
    }

    static int inputAngka(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            System.out.println("Input harus angka!");
            sc.next();
            System.out.print(msg);
        }
        return sc.nextInt();
    }
}