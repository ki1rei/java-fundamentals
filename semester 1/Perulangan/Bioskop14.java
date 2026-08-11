import java.util.Scanner;

public class Bioskop14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahTiket;
        double totalPenjualan = 0;
        double hargaTiket = 50000;

        while (true) {
            System.out.print("Masukkan jumlah tiket yang dibeli (0 untuk berhenti): ");
            jumlahTiket = sc.nextInt();

            if (jumlahTiket == 0) {
                break;
            }

            if (jumlahTiket < 0) {
                System.out.println("Input tidak valid! Silakan masukkan kembali.\n");
                continue;
            }

            double diskon = 0;
            if (jumlahTiket > 10) {
                diskon = 0.15;
            } else if (jumlahTiket > 4) {
                diskon = 0.10;
            }

            double totalBayar = (jumlahTiket * hargaTiket) - (jumlahTiket * hargaTiket * diskon);
            System.out.println("Total harga setelah diskon: Rp " + totalBayar + "\n");

            totalPenjualan += totalBayar;
        }

        System.out.println("Total penjualan tiket hari ini: Rp " + totalPenjualan);
        sc.close();
    }
}
