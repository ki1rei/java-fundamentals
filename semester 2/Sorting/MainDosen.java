import java.util.Scanner;

public class MainDosen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataDosen list = new DataDosen();
        int pilih;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Tambah Data Dosen");
            System.out.println("2. Tampil Data Dosen");
            System.out.println("3. Sorting ASC (Termuda → Tertua)");
            System.out.println("4. Sorting DSC (Tertua → Termuda)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Kode: ");
                    String kd = sc.nextLine();

                    System.out.print("Nama: ");
                    String nama = sc.nextLine();

                    System.out.print("Jenis Kelamin (L/P): ");
                    char jk = sc.nextLine().charAt(0);
                    boolean jenisKelamin = (jk == 'L' || jk == 'l');

                    System.out.print("Usia: ");
                    int usia = sc.nextInt();
                    sc.nextLine();

                    Dosen d = new Dosen(kd, nama, jenisKelamin, usia);
                    list.tambah(d);
                    break;

                case 2:
                    list.tampil();
                    break;

                case 3:
                    list.SortingASC();
                    System.out.println("Data Dosen setelah sorting ASC (Termuda → Tertua):");
                    list.tampil();
                    break;

                case 4:
                    list.sortingDSC(); // sesuai rekomendasi praktikum
                    System.out.println("Data Dosen setelah sorting DSC (Tertua → Termuda):");
                    list.tampil();
                    break;

                case 0:
                    System.out.println("Keluar program");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 0);
    }
}
