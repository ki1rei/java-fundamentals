import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Saya belajar pakai formatter Pak
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(Locale.of("id", "ID"));
        
        System.out.println("Masukkan harga motor : ");
        int x = sc.nextInt();
        System.out.println("Masukkan uang muka : ");
        int y = sc.nextInt();
        System.out.println("Masukkan lama cicilan (bulan) : ");
        int z = sc.nextInt();
        
        int hutang = x - y;
        double cicilanPokok = (double) hutang / z;
        double sisaHutang = hutang;
        
        System.out.println("\nRincian cicilan per bulan:");
        
        for (int bulan = 1; bulan <= z; bulan++) {
            double bungaPerBulan = sisaHutang * 0.01;
            double cicilan = cicilanPokok + bungaPerBulan;
            
            System.out.println("Bulan " + bulan + ": " + rupiah.format(cicilan) + " (Pokok: " + rupiah.format(cicilanPokok) + " + Bunga: " + rupiah.format(bungaPerBulan) + ")");
            
            sisaHutang -= cicilanPokok;
        }
        
        sc.close();
    }
}