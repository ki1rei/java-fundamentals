
public class TugasQueueLinkedList13 {

    TugasNodeMahasiswa13 front;
    TugasNodeMahasiswa13 rear;
    int size;
    int max;

    public TugasQueueLinkedList13(int max) {
        this.max = max;
        size = 0;
        front = rear = null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public boolean isFull() {
        return size == max;
    }

    public void clear() {
        front = rear = null;
        size = 0;
        System.out.println("Antrian berhasil dikosongkan");
    }

    public void enqueue(TugasMahasiswa13 mhs) {

        if (isFull()) {
            System.out.println("Antrian penuh");
        } else {
            TugasNodeMahasiswa13 newNode = new TugasNodeMahasiswa13(mhs, null);

            if (isEmpty()) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }

            size++;
            System.out.println(mhs.nama + " berhasil masuk antrian");
        }
    }

    public void dequeue() {

        if (isEmpty()) {
            System.out.println("Antrian masih kosong");
        } else {
            System.out.println("Mahasiswa dipanggil : ");
            front.data.tampilData();
            System.out.println();

            front = front.next;
            size--;

            if (front == null) {
                rear = null;
            }
        }
    }

    public void peekFront() {

        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Antrian terdepan : ");
            front.data.tampilData();
        }
    }

    public void peekRear() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Antrian paling akhir : ");
            rear.data.tampilData();
        }
    }

    public void print() {

        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Daftar Antrian Mahasiswa");
            TugasNodeMahasiswa13 temp = front;

            while (temp != null) {
                temp.data.tampilData();
                System.out.println();
                temp = temp.next;
            }
        }
    }

    public void jumlahAntrian() {
        System.out.println("Jumlah mahasiswa yang masih mengantre : " + size);
    }
}
