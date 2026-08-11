import java.util.Scanner;

public class studiKasus2Modifikasi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan lebar tanah (m): ");
        double lebar = input.nextDouble();

        System.out.print("Masukkan panjang tanah (m): ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan diameter kolam lingkaran (m): ");
        double diameter = input.nextDouble();

        System.out.print("Masukkan sisi kolam persegi (m): ");
        double sisiPersegi = input.nextDouble();

        double luasTanah = lebar * panjang;

        double jariJari = diameter / 2;
        double luasKolamLingkaran = Math.PI * jariJari * jariJari;

        double luasKolamPersegi = sisiPersegi * sisiPersegi;

        double totalLuasKolam = luasKolamLingkaran + luasKolamPersegi;

        double luasRumput = luasTanah - totalLuasKolam;

        System.out.println("Luas tanah untuk rumput: " + String.format("%.2f", luasRumput) + " m2");

        input.close();
    }
}
