import java.util.Scanner;

public class NilaiMahasiswa14 {

    void isianArray(int[] arr) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Nilai mahasiswa ke-" + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }
    }

    void tampilArray(int[] arr) {
        System.out.println("\nDaftar Nilai Mahasiswa:");
        for (int nilai : arr) {
            System.out.print(nilai + " ");
        }
        System.out.println();
    }

    int hitTot(int[] arr) {
        int total = 0;
        for (int nilai : arr) {
            total += nilai;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa (N): ");
        int N = sc.nextInt();

        int[] nilai = new int[N];

        NilaiMahasiswa14 nm = new NilaiMahasiswa14();

        nm.isianArray(nilai);
        nm.tampilArray(nilai);

        int total = nm.hitTot(nilai);
        System.out.println("Total nilai seluruh mahasiswa: " + total);
    }
}
