
import java.util.Scanner;

public class perulangan {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Nim : ");
        long nim = sc.nextLong();
        System.out.println("=============================");

        int bilangan = (int) (nim % 100);
        if (bilangan < 10) {
            bilangan += 10;
        }

        System.out.println("n = " + bilangan);

        for (int i = 1; i <= bilangan; i++) {
            if (i == 10 || i == 15) {
                continue;
            }

            if (i % 3 == 0) {
                System.out.print("# ");
            } else if (i % 2 == 0) {
                System.out.print(i + " ");
            } else {
                System.out.print("* ");
            }
        }
    }
}
