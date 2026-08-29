public class Digicam {
    private int resolusi;
    private int kapasitasMemori;
    private int baterai;

    public Digicam (int resolusi, int kapasitasMemori, int baterai) {
        this.resolusi = resolusi;
        this.kapasitasMemori = kapasitasMemori;
        this.baterai = baterai;
    }

    public int getResolusi(){
        return resolusi;
    }

    public void setResolusi(int resolusi){
        this.resolusi = resolusi;
    }

    public int getKapasitasMemori(){
        return kapasitasMemori;
    }

    public void setKapasitasMemori(int kapasitasMemori){
        this.kapasitasMemori = kapasitasMemori;
    }

    public int getBaterai(){
        return baterai;
    }

    public void setBaterai(int baterai){
        this.baterai = baterai;
    }

    public void ambilFoto() {
        if (kapasitasMemori > 0 && baterai > 0) {
            kapasitasMemori--;
            baterai--;
            System.out.println("Foto berhasil diambil");
        } else if (baterai <= 0) {
            System.out.println("Baterai habis");
        } else {
            System.out.println("Memori penuh");
        }
    }

    public void hapusFoto(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah foto harus lebih dari 0");
        } else {
            kapasitasMemori += jumlah;
            System.out.println(
                    jumlah + " foto berhasil dihapus"
            );
        }
    }

    public void checkMemory() {
        if (kapasitasMemori == 0) {
            System.out.println("Memori penuh");
        } else if (kapasitasMemori <= 5) {
            System.out.println("Memori hampir penuh");
        } else {
            System.out.println("Memori masih tersedia");
        }
    }

    public void printInfo() {
        System.out.println("Resolusi : " + resolusi + " MP");
        System.out.println("Kapasitas memori : " + kapasitasMemori);
        System.out.println("Baterai : " + baterai + "%");
    }
}
