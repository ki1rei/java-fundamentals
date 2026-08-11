import java.util.Scanner;

public class CariMenuKafe14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {
            "Nasi Goreng", "Mie Goreng", "Roti Bakar",
            "Kentang Goreng", "Teh Tarik", "Cappuccino", "Chocolate Ice"
        };

        System.out.print("Masukkan nama makanan yang ingin dicari: ");
        String cari = sc.nextLine();

        boolean ditemukan = false;
        int posisi = -1;

        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(cari)) {
                ditemukan = true;
                posisi = i;
                break;
            }
        }

        System.out.println();
        if (ditemukan) {
            System.out.println("Menu \"" + cari + "\" tersedia di kafe pada posisi ke-" + (posisi + 1) + ".");
        } else {
            System.out.println("Menu \"" + cari + "\" tidak tersedia di daftar menu.");
        }

    }
}
