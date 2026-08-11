import java.util.Scanner;

public class Parkir14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jenis, durasi;
        double totalPendapatan = 0;

        do {
            System.out.println("=== PROGRAM PARKIR ===");
            System.out.println("1. Mobil");
            System.out.println("2. Motor");
            System.out.println("0. Keluar");
            System.out.print("Pilih jenis kendaraan: ");
            jenis = sc.nextInt();

            if (jenis == 0) {
                break;
            }

            System.out.print("Masukkan durasi parkir (jam): ");
            durasi = sc.nextInt();

            if (durasi <= 0) {
                System.out.println("Durasi tidak valid!\n");
                continue;
            }

            double tarif;

            if (durasi > 5) {
                tarif = 12500;
            } else {
                if (jenis == 1) {
                    tarif = durasi * 3000;
                } else if (jenis == 2) {
                    tarif = durasi * 2000;
                } else {
                    System.out.println("Jenis kendaraan tidak valid!\n");
                    continue;
                }
            }

            System.out.println("Total bayar parkir: Rp " + tarif + "\n");
            totalPendapatan += tarif;

        } while (true);

        System.out.println("Total pendapatan parkir hari ini: Rp " + totalPendapatan);
        sc.close();
    }
}
