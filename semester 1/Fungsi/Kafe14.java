
import java.util.Scanner;

public class Kafe14 {

    public static void Menu(String namaPelanggan, boolean isMember, String kodePromo) {

        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (kodePromo.equals("DISKON50")) {
            System.out.println("Kode promo valid! Anda mendapatkan diskon 50%.");
        } else if (kodePromo.equals("DISKON30")) {
            System.out.println("Kode promo valid! Anda mendapatkan diskon 30%.");
        } else {
            System.out.println("Kode promo tidak valid.");
        }

        System.out.println("==== MENU RESTO KAFE ====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
    }

    public static int hitungTotalHarga14(int pilihanMenu, int banyakItem, String kodePromo) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int totalHarga = hargaItems[pilihanMenu - 1] * banyakItem;

        if (kodePromo.equals("DISKON50")) {
            System.out.println("Anda mendapatkan diskon 50%");
            totalHarga = totalHarga / 2;
        } else if (kodePromo.equals("DISKON30")) {
            System.out.println("Anda mendapatkan diskon 30%");
            totalHarga = (int) (totalHarga * 0.7);
        } else {
            System.out.println("Kode promo tidak valid, tidak ada diskon");
        }

        return totalHarga;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan kode promo : ");
        String kodePromoUser = sc.next();

        Menu("Andi", true, kodePromoUser);

        System.out.print("Berapa jenis menu yang ingin dipesan? ");
        int jumlahJenis = sc.nextInt();
        int totalKeseluruhan = 0;

        for (int i = 1; i <= jumlahJenis; i++) {
            System.out.println("\nPesanan ke-" + i);
            System.out.print("Masukkan nomor menu: ");
            int pilihanMenu = sc.nextInt();

            System.out.print("Masukkan jumlah item: ");
            int banyakItem = sc.nextInt();

            int totalPerMenu = hitungTotalHarga14(pilihanMenu, banyakItem, kodePromoUser);

            System.out.println("Total harga menu ini: Rp " + totalPerMenu);
            totalKeseluruhan += totalPerMenu;
        }

        System.out.println("\n===================================");
        System.out.println("Total keseluruhan pesanan Anda: Rp " + totalKeseluruhan);
        System.out.println("===================================");
    }
}
