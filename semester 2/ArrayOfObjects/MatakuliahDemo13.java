import java.util.Scanner;

public class MatakuliahDemo13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah Matakuliah: ");
        int jumlah = Integer.parseInt(sc.nextLine());

        Matakuliah13[] arrayOfMatakuliah = new Matakuliah13[jumlah];

        for(int i = 0; i < jumlah; i++) {
            System.out.println("Masukkan Data Matakuliah ke-" + (i + 1));
            System.out.print("Kode : ");
            String kode = sc.nextLine();
            System.out.print("Nama : ");
            String nama = sc.nextLine();
            System.out.print("Sks : ");
            int sks = Integer.parseInt(sc.nextLine());
            System.out.print("Jumlah Jam : ");
            int jumlahJam = Integer.parseInt(sc.nextLine());
            System.out.println("----------------------------------");

            arrayOfMatakuliah[i] = new Matakuliah13();
            arrayOfMatakuliah[i].tambahData(kode, nama, sks, jumlahJam);
        }

        for(int i = 0; i < jumlah; i++) {
            System.out.println("Data Matakuliah ke-" + (i + 1));
            arrayOfMatakuliah[i].cetakInfo();
        }
    }
}
