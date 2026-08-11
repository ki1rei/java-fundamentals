public class DosenMain13 {

    public static void main(String[] args) {

        Dosen13 d1 = new Dosen13();
        d1.idDosen = "D01";
        d1.nama = "Dr. Tyara";
        d1.statusAktif = true;
        d1.tahunBergabung = 2016;
        d1.bidangKeahlian = "Pemrograman";

        d1.tampilInformasi();
        d1.setStatusAktif(false);
        System.out.println("Masa Kerja: " + d1.hitungMasaKerja(2025) + " tahun");
        d1.ubahKeahlian("Basis Data");
        d1.tampilInformasi();

        Dosen13 d2 = new Dosen13("D02", "Dr. Firstyara", true,
                2018, "Jaringan Komputer");

        d2.tampilInformasi();
        System.out.println("Masa Kerja: " + d2.hitungMasaKerja(2025) + " tahun");
        d2.setStatusAktif(true);
        d2.ubahKeahlian("Keamanan Siber");
        d2.tampilInformasi();
    }
}
