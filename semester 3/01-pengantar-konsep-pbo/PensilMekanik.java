public class PensilMekanik extends Pensil{
    private double ukuranIsi;
    private int jumlahIsi;

    public PensilMekanik (String warna, String jenis, int panjang, double ukuranIsi, int jumlahIsi) {
        super(warna, jenis, panjang);
        this.ukuranIsi = ukuranIsi;
        this.jumlahIsi = jumlahIsi;
    }

    public double getUkuranIsi() {
        return ukuranIsi;
    }

    public void setUkuranIsi(double ukuranIsi){
        this.ukuranIsi = ukuranIsi;
    }

    public int getJumlahIsi(){
        return jumlahIsi;
    }

    public void setJumlahIsi(int jumlahIsi){
        this.jumlahIsi = jumlahIsi;
    }

    @Override
    public void menulis(){
        System.out.println("Pensil Mekanik ini digunakan untuk menulis");
    }

    public void gunakanIsi() {
        if (jumlahIsi > 0) {
            jumlahIsi--;
            System.out.println("Satu isi pensil digunakan");
        } else {
            System.out.println("Isi pensil habis. Silakan isi ulang");
        }
    }

    public void isiUlang(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah isi harus lebih dari 0");
        } else {
            jumlahIsi += jumlah;
            System.out.println(
                    jumlah + " isi pensil berhasil ditambahkan"
            );
        }
    }

    public void printInfo() {
        System.out.println("Warna : " + getWarna());
        System.out.println("Panjang : " + getPanjang() + " cm");
        System.out.println("Jenis : " + getJenis());
        System.out.println("Ukuran isi : " + ukuranIsi + " mm");
        System.out.println("Jumlah isi : " + jumlahIsi);
    }
}
