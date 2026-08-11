import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(Locale.of("id", "ID"));
        System.out.println("Masukkan jarak perjalanan Malang ke Surabaya (km) : ");
        double jarakKm = sc.nextDouble();
        
        double konsumsiPerKm = 1.0 / 2.0;
        int hargaPerLiter = 10000;
        
        double totalLiterDibutuhkan = jarakKm * konsumsiPerKm;
        double totalBiayaBensin = totalLiterDibutuhkan * hargaPerLiter;
        
        System.out.println("Jarak perjalanan: " + jarakKm + " km");
        System.out.println("Konsumsi bensin: " + totalLiterDibutuhkan + " liter");
        System.out.println("Biaya bensin yang diperlukan untuk perjalanan tersebut: " + rupiah.format(totalBiayaBensin));
        
        sc.close();
    }
}