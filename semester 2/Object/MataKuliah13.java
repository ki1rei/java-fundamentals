public class MataKuliah13 {

    String kodeMK;
    String nama;
    int sks;
    int jumlahJam;

    public MataKuliah13() {
    }

    public MataKuliah13(String kodeMK, String nama, int sks, int jumlahJam) {
        this.kodeMK = kodeMK;
        this.nama = nama;
        this.sks = sks;
        this.jumlahJam = jumlahJam;
    }

    void tampilInformasi() {
        System.out.println("Kode MK : " + kodeMK);
        System.out.println("Nama MK : " + nama);
        System.out.println("SKS : " + sks);
        System.out.println("Jumlah Jam : " + jumlahJam);
    }

    void ubahSKS(int sksBaru) {
        if (sksBaru > 0) {
            int sksLama = sks;
            sks = sksBaru;
            System.out.println("SKS berhasil diubah dari " + sksLama + " menjadi " + sks);
        } else {
            System.out.println("SKS tidak valid. Harus lebih dari 0.");
        }
    }

    void tambahJam(int jam) {
        if (jam > 0) {
            jumlahJam += jam;
            System.out.println("Jumlah jam berhasil ditambah " + jam + " jam. Total jam sekarang: " + jumlahJam);
        } else {
            System.out.println("Penambahan jam tidak valid.");
        }
    }

    void kurangiJam(int jam) {
        if (jam > 0) {
            if (jumlahJam >= jam) {
                jumlahJam -= jam;
                System.out.println("Jumlah jam berhasil dikurangi " + jam + " jam. Total jam sekarang: " + jumlahJam);
            } else {
                System.out.println("Pengurangan tidak dapat dilakukan. Jam tidak mencukupi.");
            }
        } else {
            System.out.println("Pengurangan jam tidak valid.");
        }
    }
}
