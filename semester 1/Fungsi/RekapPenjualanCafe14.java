import java.util.Scanner;

public class RekapPenjualanCafe14 {

    String[] menu;
    int[][] penjualan;
    Scanner sc = new Scanner(System.in);

    void setup() {
        System.out.print("Masukkan jumlah menu: ");
        int jmlMenu = sc.nextInt();

        System.out.print("Masukkan jumlah hari penjualan: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        menu = new String[jmlMenu];
        penjualan = new int[jmlMenu][jmlHari];

        for (int i = 0; i < jmlMenu; i++) {
            System.out.print("Nama menu ke-" + (i + 1) + ": ");
            menu[i] = sc.nextLine();
        }
    }
    void inputData() {
        System.out.println("\n=== Input Data Penjualan ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.println(menu[i] + ":");
            for (int j = 0; j < penjualan[i].length; j++) {
                System.out.print("  Hari ke-" + (j + 1) + ": ");
                penjualan[i][j] = sc.nextInt();
            }
        }
    }

    void tampilData() {
        System.out.println("\n=== Tabel Penjualan ===");
        System.out.printf("%-20s", "Menu");
        
        for (int h = 1; h <= penjualan[0].length; h++) {
            System.out.printf("H%d  ", h);
        }
        System.out.println();

        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%-20s", menu[i]);
            for (int j = 0; j < penjualan[i].length; j++) {
                System.out.printf("%d   ", penjualan[i][j]);
            }
            System.out.println();
        }
    }

    void tampilMenuTertinggi() {
        int max = -1;
        int idx = 0;

        for (int i = 0; i < menu.length; i++) {
            int total = 0;
            for (int j = 0; j < penjualan[i].length; j++) {
                total += penjualan[i][j];
            }

            if (total > max) {
                max = total;
                idx = i;
            }
        }

        System.out.println("\nMenu dengan total penjualan tertinggi: " +
                menu[idx] + " (" + max + ")");
    }

    void tampilRataRata() {
        System.out.println("\n=== Rata-rata Penjualan ===");
        for (int i = 0; i < menu.length; i++) {
            int total = 0;
            for (int j = 0; j < penjualan[i].length; j++) {
                total += penjualan[i][j];
            }
            double rata = (double) total / penjualan[i].length;
            System.out.println(menu[i] + " → " + rata);
        }
    }

    public static void main(String[] args) {
        RekapPenjualanCafe14 r = new RekapPenjualanCafe14();
        r.setup();
        r.inputData();
        r.tampilData();
        r.tampilMenuTertinggi();
        r.tampilRataRata();
    }
}
