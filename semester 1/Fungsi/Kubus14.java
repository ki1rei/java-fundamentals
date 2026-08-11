public class Kubus14 {

    int hitungVolume(int s) {
        return s * s * s;
    }

    int hitungLuasPermukaan(int s) {
        return 6 * s * s;
    }

    public static void main(String[] args) {
        Kubus14 k = new Kubus14();
        int sisi = 5;

        System.out.println("Volume kubus: " + k.hitungVolume(sisi));
        System.out.println("Luas permukaan kubus: " + k.hitungLuasPermukaan(sisi));
    }
}
