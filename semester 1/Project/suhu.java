import java.util.InputMismatchException;
import java.util.Scanner;

public class suhu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan = 0;

        do {
            try {
                System.out.println("\n=== Aplikasi Konversi Suhu ===");
                System.out.println("1. Celsius ke Fahrenheit");
                System.out.println("2. Celsius ke Kelvin");
                System.out.println("3. Fahrenheit ke Celsius");
                System.out.println("4. Fahrenheit ke Kelvin");
                System.out.println("5. Kelvin ke Celsius");
                System.out.println("6. Kelvin ke Fahrenheit");
                System.out.println("7. Exit");
                System.out.print("Pilih konversi (1-7): ");
                pilihan = input.nextInt();

                if (pilihan >= 1 && pilihan <= 6) {
                    System.out.print("Masukkan suhu: ");
                    double suhu = input.nextDouble();
                    double hasil = 0;

                    switch (pilihan) {
                        case 1: // C -> F
                            hasil = (suhu * 9/5) + 32;
                            System.out.printf("Hasil: %.2f °F%n", hasil);
                            break;
                        case 2: // C -> K
                            hasil = suhu + 273.15;
                            System.out.printf("Hasil: %.2f K%n", hasil);
                            break;
                        case 3: // F -> C
                            hasil = (suhu - 32) * 5/9;
                            System.out.printf("Hasil: %.2f °C%n", hasil);
                            break;
                        case 4: // F -> K
                            hasil = (suhu - 32) * 5/9 + 273.15;
                            System.out.printf("Hasil: %.2f K%n", hasil);
                            break;
                        case 5: // K -> C
                            hasil = suhu - 273.15;
                            System.out.printf("Hasil: %.2f °C%n", hasil);
                            break;
                        case 6: // K -> F
                            hasil = (suhu - 273.15) * 9/5 + 32;
                            System.out.printf("Hasil: %.2f °F%n", hasil);
                            break;
                    }
                } else if (pilihan == 7) {
                    System.out.println("Terima kasih telah menggunakan aplikasi ini!");
                } else {
                    System.out.println("Pilihan tidak ada, coba lagi.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                input.nextLine(); 
            }
        } while (pilihan != 7);

        input.close();
    }
}
