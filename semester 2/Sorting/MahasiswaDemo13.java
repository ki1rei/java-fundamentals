
import java.util.Scanner;

public class MahasiswaDemo13 {

    public static void main(String[] args) {

        MahasiswaBerprestasi13 list = new MahasiswaBerprestasi13();

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.println("Masukkan Data Mahasiswa ke-" + (i + 1));

            System.out.print("NIM  : ");
            String nim = sc.nextLine();

            System.out.print("Nama : ");
            String nama = sc.nextLine();

            System.out.print("Kelas: ");
            String kelas = sc.nextLine();

            System.out.print("IPK  : ");
            double ipk = sc.nextDouble();
            sc.nextLine();

            System.out.println("-----------------------------------");

            Mahasiswa13 m = new Mahasiswa13(nim, nama, kelas, ipk);
            list.tambah(m);
        }

        System.out.println("Data yang sudah terurut menggunakan INSERTION SORT (ASC)");
        list.insertionSort();
        list.tampil();

    }
}
