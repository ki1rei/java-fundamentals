public class studiKasus1 {
    public static void main(String[] args) {
        int gajiPokok = 3000000;
        int tunjanganPerAnak = 150000;
        int jumlahAnak = 3;
        double potonganPensiun = 0.05;

        int totalTunjangan = tunjanganPerAnak * jumlahAnak;
        double potongan = gajiPokok * potonganPensiun;
        double gajiBersih = gajiPokok + totalTunjangan - potongan;

        System.out.println("Gaji Bersih: Rp " + gajiBersih);
    }
}
