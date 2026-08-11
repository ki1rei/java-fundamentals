import java.util.Scanner;

public class RoyalDelishMain13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DoubleLinkedListPembeli13 antrian = new DoubleLinkedListPembeli13();

        DoubleLinkedListPesanan13 pesananList = new DoubleLinkedListPesanan13();

        int pilihan;

        do {

            System.out.println("\n================================");
            System.out.println("SISTEM ANTRIAN ROYAL DELISH");
            System.out.println("================================");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian dan Pesan");
            System.out.println("4. Laporan Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {

                case 1:

                    System.out.print("Nama Pembeli : ");
                    String nama = sc.nextLine();

                    System.out.print("No HP : ");
                    String hp = sc.nextLine();

                    Pembeli13 pembeli = new Pembeli13(nama, hp);

                    antrian.tambahAntrian(pembeli);

                    break;

                case 2:

                    antrian.cetakAntrian();

                    break;

                case 3:

                    System.out.print("Masukkan No Antrian : ");
                    int noAntrian = sc.nextInt();
                    sc.nextLine();

                    Pembeli13 pembeliDilayani = antrian.hapusAntrian(noAntrian);

                    if (pembeliDilayani == null) {
                        System.out.println("Nomor antrian tidak ditemukan!");
                    } else {

                        System.out.print("Kode Pesanan : ");
                        int kode = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nama Pesanan : ");
                        String namaPesanan = sc.nextLine();

                        System.out.print("Harga : ");
                        int harga = sc.nextInt();
                        sc.nextLine();

                        Pesanan13 pesanan = new Pesanan13(kode, namaPesanan, harga);

                        pesananList.tambahPesanan(
                                pesanan,
                                pembeliDilayani.namaPembeli
                        );

                        System.out.println(pembeliDilayani.namaPembeli + " telah memesan " + namaPesanan);
                    }

                    break;

                case 4:

                    pesananList.tampilLaporan();

                    break;

                case 0:

                    System.out.println("Program selesai.");

                    break;

                default:

                    System.out.println("Menu tidak valid!");
            }

        } while (pilihan != 0);

        sc.close();
    }
}