import java.util.Scanner;
public class Kafe14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Masukkan jumlah pesanan : ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        String[] pesanan = new String [jumlah];
        double [] hargaPesanan = new double[jumlah] ; 

        double total = 0;

        for(int i = 0; i < jumlah; i ++) {
            System.out.print("Masukkan pesanan ke-" + (i+1) + " : ");
            pesanan[i] = sc.nextLine();
            System.out.print("Masukkan harga pesanan ke-" + (i+1) + " : ");
            hargaPesanan[i] = sc.nextDouble();
            sc.nextLine();
            total+=hargaPesanan[i];
        }

        System.out.println("\nDaftar Pesanan Pelanggan");
        for (int i = 0; i < jumlah; i++) {
            System.out.println((i+1) + ". " + pesanan[i] + ": " + hargaPesanan[i]);
        }

        System.out.println("\nTotal biaya pesanan: Rp" + total);

    }
}
