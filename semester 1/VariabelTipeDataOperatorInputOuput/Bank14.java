import java.util.Scanner;

public class Bank14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jml_tabungan_awal, lama_menabung;
        double jml_tabungan_akhir, bunga;
        double prosentase_bunga = 0.02;

        System.out.print("Masukkan jumlah tabungan awal: ");
        jml_tabungan_awal = input.nextInt();
        System.out.print("Masukkan lama menabung (tahun): ");
        lama_menabung = input.nextInt();

        bunga = lama_menabung * prosentase_bunga * jml_tabungan_awal;
        jml_tabungan_akhir = bunga + jml_tabungan_awal;

        System.out.println("Bunga = Rp " + bunga);
        System.out.println("Jumlah Tabungan Akhir = Rp " + jml_tabungan_akhir);

        input.close();
    }
}
