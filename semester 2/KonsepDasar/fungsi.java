public class fungsi {

    static int[][] stock = {
        {10, 5, 15, 7},
        {6, 11, 9, 12},
        {2, 10, 10, 5},
        {5, 7, 12, 9}
    };

    static int[] harga = {75000, 50000, 60000, 10000};
    static String[] namaCabang = {
        "RoyalGarden 1",
        "RoyalGarden 2",
        "RoyalGarden 3",
        "RoyalGarden 4"
    };
    static void hitungPendapatan() {

        for (int i = 0; i < stock.length; i++) {

            int totalPendapatan = 0;

            for (int j = 0; j < stock[i].length; j++) {
                totalPendapatan += stock[i][j] * harga[j];
            }

            System.out.println(namaCabang[i]);
            System.out.println("Pendapatan : Rp " + totalPendapatan);

            if (totalPendapatan > 1500000) {
                System.out.println("Status     : Sangat Baik");
            } else {
                System.out.println("Status     : Perlu Evaluasi");
            }

            System.out.println("----------------------------");
        }
    }
    public static void main(String[] args) {
        hitungPendapatan();
    }
}
