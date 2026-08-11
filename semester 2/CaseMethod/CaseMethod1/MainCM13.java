
import java.util.Scanner;

public class MainCM13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Mahasiswa13[] mhs = {
            new Mahasiswa13("22001", "Andi", "Teknik Informatika"),
            new Mahasiswa13("22002", "Budi", "Teknik Informatika"),
            new Mahasiswa13("22003", "Citra", "Sistem Informasi Bisnis")
        };

        Buku13[] buku = {
            new Buku13("B001", "Algoritma", 2020),
            new Buku13("B002", "Basis Data", 2019),
            new Buku13("B003", "Pemrograman", 2021),
            new Buku13("B004", "Fisika", 2024)
        };

        Peminjaman13[] pinjam = {
            new Peminjaman13(mhs[0], buku[0], 7),
            new Peminjaman13(mhs[1], buku[1], 3),
            new Peminjaman13(mhs[2], buku[2], 10),
            new Peminjaman13(mhs[2], buku[3], 6),
            new Peminjaman13(mhs[0], buku[1], 4)
        };

        int pilih;
        do {
            System.out.println("\n=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda");
            System.out.println("5. Cari Berdasarkan NIM");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    System.out.println("\nDaftar Mahasiswa:");
                    for (Mahasiswa13 m : mhs) {
                        m.tampilMahasiswa();
                    }
                    break;

                case 2:
                    System.out.println("\nDaftar Buku:");
                    for (Buku13 b : buku) {
                        b.tampilBuku();
                    }
                    break;

                case 3:
                    System.out.println("\nData Peminjaman:");
                    for (Peminjaman13 p : pinjam) {
                        p.tampil();
                    }
                    break;

                case 4:
                    ProsesData13.insertionSorting(pinjam);
                    System.out.println("\nSetelah diurutkan (Denda terbesar):");
                    for (Peminjaman13 p : pinjam) {
                        p.tampil();
                    }
                    break;

                case 5:
                    ProsesData13.insertionSortingNIM(pinjam);
                    System.out.print("Masukkan NIM: ");
                    String cari = sc.next();

                    int idx = ProsesData13.binarySearching(pinjam, cari);

                    if (idx != -1) {
                        int i = idx;

                        while (i >= 0 && pinjam[i].mhs.nim.equals(cari)) {
                            i--;
                        }
                        i++;

                    
                        while (i < pinjam.length && pinjam[i].mhs.nim.equals(cari)) {
                            pinjam[i].tampil();
                            i++;
                        }
                    } else {
                        System.out.println("Data tidak ditemukan!");
                    }
                    break;
            }

        } while (pilih != 0);
    }
}
