public class PensilKayu extends Pensil {
    private String jenisKayu;
    private String tingkatKekerasan;

    public PensilKayu(String warna, String jenis, int panjang, String jenisKayu, String tingkatKekerasan) {
        super(warna, jenis, panjang);
        this.jenisKayu = jenisKayu;
        this.tingkatKekerasan = tingkatKekerasan;
    }

    public String getJenisKayu() {
        return jenisKayu;
    }

    public void setJenisKayu(String jenisKayu) {
        this.jenisKayu = jenisKayu;
    }

    public String getTingkatKekerasan() {
        return tingkatKekerasan;
    }

    public void setTingkatKekerasan(String tingkatKekerasan) {
        this.tingkatKekerasan = tingkatKekerasan;
    }

    @Override
    public void menulis() {
        System.out.println("Pensil Kayu ini digunakan untuk menulis");
    }

    public void checkTingkatKekerasan() {
        if (tingkatKekerasan.equalsIgnoreCase("H") || tingkatKekerasan.equalsIgnoreCase("2H") || tingkatKekerasan.equalsIgnoreCase("3H")) {
            System.out.println("Pensil ini punya inti yang keras dan goresannya tipis");

        } else if (tingkatKekerasan.equalsIgnoreCase("HB") || tingkatKekerasan.equalsIgnoreCase("F")) {
            System.out.println("Pensil ini tingkat kekerasannya sedang");

        } else if (tingkatKekerasan.equalsIgnoreCase("B") || tingkatKekerasan.equalsIgnoreCase("2B") || tingkatKekerasan.equalsIgnoreCase("4B")
            || tingkatKekerasan.equalsIgnoreCase("6B")) {
            System.out.println("Pensil ini punya inti yang lunak dan goresannya lebih hitam");

        } else {
            System.out.println("Tingkat kekerasan tidak diketahui");
        }
    }

    public void checkJenisKayu() {
        if (jenisKayu.equalsIgnoreCase("Cedar")) {
            System.out.println("Pensil ini menggunakan kayu cedar yang mudah diraut");
        } else {
            System.out.println("Jenis kayu yang digunakan adalah " + jenisKayu);
        }
    }

    @Override
    public void printInfo() {
        System.out.println("Warna : " + getWarna());
        System.out.println("Panjang : " + getPanjang() + " cm");
        System.out.println("Jenis : " + getJenis());
        System.out.println("Jenis kayu : " + jenisKayu);
        System.out.println("Tingkat kekerasan : " + tingkatKekerasan);
    }
}
