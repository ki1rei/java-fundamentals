public class ContohVariabel14 {
    public static void main(String[] args) {
        String salahSatuHobiSayaAdalah = "Main Petak Umpet";
        boolean isPandai = true;
        char jenisKelamin = 'P';
        byte umurSayaSekarang = 20;
        double ipk = 3.24, tinggiBadan = 1.78;

        System.out.println(salahSatuHobiSayaAdalah);
        System.out.println("Apakah Pandai : " +isPandai);
        System.out.println("Jenis Kelamin : " + jenisKelamin);
        System.out.println("Umurku saat ini : " + umurSayaSekarang);
        System.out.println(String.format("Saya berIPK %.2f dengan tinggi badan %.2f", ipk, tinggiBadan));

    }
}
