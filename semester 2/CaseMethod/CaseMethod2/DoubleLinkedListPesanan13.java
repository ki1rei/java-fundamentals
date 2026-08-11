
public class DoubleLinkedListPesanan13 {

    NodePesanan13 head;
    NodePesanan13 tail;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahPesanan(Pesanan13 pesanan, String namaPembeli) {
        NodePesanan13 newNode = new NodePesanan13(null, pesanan, namaPembeli, null);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void sortPesanan() {
        if (head == null) {
            return;
        }

        boolean swapped;

        do {
            swapped = false;
            NodePesanan13 current = head;

            while (current.next != null) {

                if (current.pesanan.namaPesanan.compareToIgnoreCase(current.next.pesanan.namaPesanan) > 0) {

                    Pesanan13 tempPesanan = current.pesanan;
                    String tempPembeli = current.namaPembeli;

                    current.pesanan = current.next.pesanan;
                    current.namaPembeli = current.next.namaPembeli;

                    current.next.pesanan = tempPesanan;
                    current.next.namaPembeli = tempPembeli;

                    swapped = true;
                }

                current = current.next;
            }

        } while (swapped);
    }

    public void tampilLaporan() {
        if (isEmpty()) {
            System.out.println("Belum ada pesanan!");
            return;
        }

        sortPesanan();

        int totalPendapatan = 0;

        System.out.println("============================================================");
        System.out.println("LAPORAN PESANAN (URUT NAMA PESANAN)");
        System.out.println("============================================================");

        System.out.printf("%-10s %-20s %-15s %-10s\n","Kode", "Nama Pesanan", "Pembeli", "Harga");

        NodePesanan13 current = head;

        while (current != null) {
            System.out.printf("%-10d %-20s %-15s %-10d\n", current.pesanan.kodePesanan, current.pesanan.namaPesanan, current.namaPembeli, current.pesanan.harga);

            totalPendapatan += current.pesanan.harga;

            current = current.next;
        }

        System.out.println("============================================================");
        System.out.println("Total Pendapatan : Rp " + totalPendapatan);
    }
}


