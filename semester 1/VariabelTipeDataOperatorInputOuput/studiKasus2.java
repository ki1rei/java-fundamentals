public class studiKasus2 {
    public static void main(String[] args) {
        int lebar = 50;
        int panjang = 100;
        int diameter = 2;
        int sisiPersegi = 2;

        int luasTanah = lebar * panjang;

        double jariJari = diameter / 2.0;
        double luasKolamLingkaran = Math.PI * jariJari * jariJari;

        int luasKolamPersegi = sisiPersegi * sisiPersegi;

        double totalLuasKolam = luasKolamLingkaran + luasKolamPersegi;

        double luasRumput = luasTanah - totalLuasKolam;

        System.out.println("Luas tanah untuk rumput: " + String.format("%.2f", luasRumput) + " m2");
    }
}
