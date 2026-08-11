import java.util.Scanner;

public class SurveiKepuasan14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survey;
        int responden = 10;
        int pertanyaan = 6;
        survey = new int[responden][pertanyaan];

        System.out.println("=== SURVEI KEPUASAN PELANGGAN ===");
        System.out.println("Skala penilaian: 1-5");
        System.out.println("(1=Sangat Tidak Puas, 5=Sangat Puas)");
        System.out.println();

        int i = 0;
        while (i < responden) {
            System.out.println("-- Responden " + (i + 1) + " --");
            int j = 0;
            while (j < pertanyaan) {
                int nilai;
                while (true) {
                    System.out.print("Pertanyaan " + (j + 1) + " (1-5): ");
                    nilai = sc.nextInt();
                    if (nilai >= 1 && nilai <= 5) {
                        break;
                    } else {
                        System.out.println("Input tidak valid! Masukkan angka 1-5.");
                    }
                }
                survey[i][j] = nilai;
                j++;
            }
            System.out.println();
            i++;
        }

        System.out.println("\n=== RATA-RATA KEPUASAN PER RESPONDEN ===");
        double rataResponden = 0;
        double total;
        
        i = 0;
        while (i < responden) {
            total = 0;
            int j = 0;
            while (j < pertanyaan) {
                total += survey[i][j];
                j++;
            }
            rataResponden = total / 6.0;
            System.out.printf("Responden %2d : %.2f\n", (i + 1), rataResponden);
            i++;
        }

        System.out.println("\n=== RATA-RATA PER PERTANYAAN ===");
        double rataPertanyaan = 0;
        
        int j = 0;
        while (j < pertanyaan) {
            total = 0;
            i = 0;
            while (i < responden) {
                total += survey[i][j];
                i++;
            }
            rataPertanyaan = total / 10.0;
            System.out.printf("Pertanyaan %d : %.2f\n", (j + 1), rataPertanyaan);
            j++;
        }

        System.out.println("\n=== RATA-RATA KEPUASAN KESELURUHAN ===");
        double rataKeseluruhan;
        double totalKeseluruhan = 0;
        double jumlahData = 10 * 6;

        i = 0;
        while (i < responden) {
            j = 0;
            while (j < pertanyaan) {
                totalKeseluruhan += survey[i][j];
                j++;
            }
            i++;
        }

        rataKeseluruhan = totalKeseluruhan / jumlahData;
        System.out.printf("Rata-rata Total : %.2f\n", rataKeseluruhan);
    }
}
