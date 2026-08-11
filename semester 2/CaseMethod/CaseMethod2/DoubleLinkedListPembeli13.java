
public class DoubleLinkedListPembeli13 {

    NodePembeli13 head;
    NodePembeli13 tail;
    int nomor = 1;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahAntrian(Pembeli13 pembeli) {
        NodePembeli13 newNode = new NodePembeli13(null, nomor, pembeli, null);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        System.out.println("Antrian berhasil ditambahkan dengan nomor: " + nomor);
        nomor++;
    }

    public void cetakAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian Kosong");
            return;
        }
        System.out.println("==============================================");
        System.out.println("Daftar Antrian Pembeli");
        System.out.println("==============================================");
        System.out.printf("%-15s %-15s %-15s\n", "No Antrian", "Nama", "No HP");

        NodePembeli13 current = head;

        while (current != null) {
            System.out.printf("%-15d %-15s %-15s\n", current.nomorAntrian, current.pembeli.namaPembeli, current.pembeli.noHp);

            current = current.next;
        }
    }

    public NodePembeli13 cariNomorAntrian (int nomor) {
        NodePembeli13 current = head;

        while (current != null) {
            if (current.nomorAntrian == nomor) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public Pembeli13 hapusAntrian (int nomorAntrian) {
        NodePembeli13 target = cariNomorAntrian(nomorAntrian);

        if (target == null) {
            return null;
        }

        if (head == tail) {
            head = tail = null;
        } else if (target == head) {
            head = head.next;
            head.prev = null;
        } else {
            target.prev.next = target.next;
            target.next.prev = target.prev;
        }
        return target.pembeli;
    }
}
