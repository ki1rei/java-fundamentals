
import java.util.Scanner;

public class TugasQueueMain13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TugasQueueLinkedList13 antrian = new TugasQueueLinkedList13(10);

        int pilih;

        do {
            System.out.println("\n===== ANTRIAN UNIT KEMAHASISWAAN =====");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Panggil Antrian");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Antrian Terdepan");
            System.out.println("5. Lihat Antrian Paling Akhir");
            System.out.println("6. Jumlah Mahasiswa Mengantre");
            System.out.println("7. Kosongkan Antrian");
            System.out.println("8. Cek Antrian Kosong");
            System.out.println("9. Cek Antrian Penuh");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {

                case 1:
                    System.out.print("NIM        : ");
                    String nim = sc.nextLine();

                    System.out.print("Nama       : ");
                    String nama = sc.nextLine();

                    System.out.print("Jurusan    : ");
                    String jurusan = sc.nextLine();

                    System.out.print("Keperluan  : ");
                    String keperluan = sc.nextLine();

                    TugasMahasiswa13 mhs = new TugasMahasiswa13(nim, nama, jurusan, keperluan);
                    antrian.enqueue(mhs);
                    break;

                case 2:
                    antrian.dequeue();
                    break;

                case 3:
                    antrian.print();
                    break;

                case 4:
                    antrian.peekFront();
                    break;

                case 5:
                    antrian.peekRear();
                    break;

                case 6:
                    antrian.jumlahAntrian();
                    break;

                case 7:
                    antrian.clear();
                    break;

                case 8:
                    System.out.println("Apakah antrian kosong? " + antrian.isEmpty());
                    break;

                case 9:
                    System.out.println("Apakah antrian penuh? " + antrian.isFull());
                    break;

                case 0:
                    System.out.println("Program selesai");
                    break;

                default:
            }
        } while (pilih != 0);
    }
}
