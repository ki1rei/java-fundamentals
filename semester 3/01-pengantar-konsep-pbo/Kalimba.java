public class Kalimba {
    private int jumlahTuts;
    private String warna;
    private String bahan;

    public Kalimba (int jumlahTuts, String warna, String bahan){
        this.jumlahTuts = jumlahTuts;
        this.warna = warna;
        this.bahan = bahan;
    }

    public int getJumlahTuts(){
        return jumlahTuts;
    }

    public void setJumlahTuts(int jumlahTuts){
        this.jumlahTuts = jumlahTuts;
    }

    public String getWarna(){
        return warna;
    }

    public void setWarna(String warna){
        this.warna = warna;
    }

    public String getBahan(){
        return bahan;
    }

    public void setBahan(String bahan){
        this.bahan = bahan;
    }

    public void petik() {
        System.out.println("Kalimba ini dimainkan dengan cara dipetik");
    }

    public void checkMaterial() {
        if (bahan.equalsIgnoreCase("Akrilik")) {
            System.out.println("Kalimba ini menggunakan bahan akrilik yang transparan");
        } else {
            System.out.println("Kalimba menggunakan bahan " + bahan);
        }
    }

    public void checkTuts(int nomorTuts) {
        if (nomorTuts < 1 || nomorTuts > jumlahTuts) {
            System.out.println("Nomor tuts tidak tersedia");
        } else {
            System.out.println("Tuts " + nomorTuts + " dapat dimainkan");
        }
    }

    public void printInfo() {
        System.out.println("Jumlah tuts : " + jumlahTuts);
        System.out.println("Bahan : " + bahan);
        System.out.println("Warna : " + warna);
    }
}
