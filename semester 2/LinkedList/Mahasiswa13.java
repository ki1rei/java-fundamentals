public class Mahasiswa13 {

    String nim;
    String nama;
    String kelas;
    double ipk;

    Mahasiswa13() {

    }

    Mahasiswa13(String nm, String name, String kls, double ip) {
        nim = nm;
        nama = name;
        kelas = kls;
        ipk = ip;
    }

    void tampilInformasi() {
        System.out.printf("%-10s %-12s %-5s %.1f\n", nama, nim, kelas, ipk);
    }
}
