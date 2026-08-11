
public class ProsesData13 {

    static void insertionSorting(Peminjaman13[] data) {
        for (int i = 1; i < data.length; i++) {
            Peminjaman13 temp = data[i];
            int j = i - 1;

           
            while (j >= 0 && data[j].denda < temp.denda) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = temp;
        }
    }

    static void insertionSortingNIM(Peminjaman13[] data) {
        for (int i = 1; i < data.length; i++) {
            Peminjaman13 temp = data[i];
            int j = i - 1;

            while (j >= 0 && data[j].mhs.nim.compareTo(temp.mhs.nim) > 0) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = temp;
        }
    }

    static int binarySearching(Peminjaman13[] data, String nim) {
        int left = 0, right = data.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (data[mid].mhs.nim.equals(nim)) {
                return mid;
            } else if (data[mid].mhs.nim.compareTo(nim) < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
