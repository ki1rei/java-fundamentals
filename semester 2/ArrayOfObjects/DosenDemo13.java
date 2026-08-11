import java.util.Scanner;
public class DosenDemo13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah dosen: ");
        int jumlah = Integer.parseInt(sc.nextLine());

        Dosen13[] arrayOfDosen = new Dosen13[jumlah];

        for(int i = 0; i < jumlah; i++) {
            System.out.println("Masukkan Data Dosen ke-" + (i + 1));
            System.out.print("Kode : ");
            String kode = sc.nextLine();
            System.out.print("Nama : ");
            String nama = sc.nextLine();
            System.out.print("Jenis Kelamin (true=Laki-laki, false=Perempuan) : ");
            Boolean jenisKelamin = Boolean.parseBoolean(sc.nextLine());
            System.out.print("Usia : ");
            int usia = Integer.parseInt(sc.nextLine());
            System.out.println("--------------------------------------");

            arrayOfDosen[i] = new Dosen13(kode, nama, jenisKelamin, usia);
        }

        System.out.println("\n===== DATA DOSEN =====");
        for(Dosen13 d : arrayOfDosen) {
            d.cetakInfo();
        }
    }
}
