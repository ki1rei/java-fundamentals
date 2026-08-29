public class Pensil {
    private String warna;
    private int panjang;
    private String jenis;

    public Pensil(String warna, String jenis, int panjang) {
        this.warna = warna;
        this.jenis = jenis;
        this.panjang = panjang;

    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public int getPanjang() {
        return panjang;
    }

    public void setPanjang(int panjang) {
        this.panjang = panjang;
    }

    public String getJenis() {
        return jenis;
    }

    public void menulis() {
        System.out.println("Pensil ini digunakan untuk menulis");
    }

    public void meraut(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah Raut harus lebih dari 0");
        } else if (panjang - jumlah < 5) {
            System.out.println("Panjang ujung pensil masih terlalu pendek");
        } else {
            panjang -= jumlah;
            System.out.println("Pensil berhasil diraut");
        }
    }

    public void checkCondition() {
        if (panjang <= 5) {
            System.out.println("Pensil sudah terlalu pendek");
        } else if (panjang <= 10) {
            System.out.println("Pensil sudah cukup pendek");
        } else {
            System.out.println("Kondisi pensil masih sangat baik");
        }
    }

    public void printInfo() {
        System.out.println("Warna : " + warna);
        System.out.println("Panjang : " + panjang + " cm");
        System.out.println("Jenis : " + jenis);
    }
}
