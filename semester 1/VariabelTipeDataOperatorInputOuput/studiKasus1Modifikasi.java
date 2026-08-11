import java.util.Scanner;

public class studiKasus1Modifikasi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan gaji pokok: Rp ");
        int gajiPokok = input.nextInt();
  
        System.out.print("Masukkan tunjangan per anak: Rp ");
        int tunjanganPerAnak = input.nextInt();

        System.out.print("Masukkan jumlah anak: ");
        int jumlahAnak = input.nextInt();

        double potonganPensiun = 0.05;

        int totalTunjangan = tunjanganPerAnak * jumlahAnak;

        double potongan = gajiPokok * potonganPensiun;

        double gajiBersih = gajiPokok + totalTunjangan - potongan;

        System.out.println("Gaji Bersih: Rp " + gajiBersih);

        input.close();
    }
}