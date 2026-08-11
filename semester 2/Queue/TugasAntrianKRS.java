public class TugasAntrianKRS {

    TugasMahasiswa[] data;
    int front, rear, size, max;
    int jumlahDiproses;

    public TugasAntrianKRS(int max) {
        this.max = max;
        data = new TugasMahasiswa[max];
        front = 0;
        rear = -1;
        size = 0;
        jumlahDiproses = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == max;
    }

    public void clear() {
        front = 0;
        rear = -1;
        size = 0;
        jumlahDiproses = 0;
        System.out.println("Antrian dikosongkan");
    }

    public void tambahAntrian(TugasMahasiswa mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh!");
            return;
        }
        rear = (rear + 1) % max;
        data[rear] = mhs;
        size++;
        System.out.println(mhs.nama + " masuk antrian.");
    }

    public void prosesKRS() {
        if (jumlahDiproses >= 30) {
            System.out.println("Kuota DPA sudah penuh (30 mahasiswa).");
            return;
        }
        if (size < 2) {
            System.out.println("Minimal 2 mahasiswa untuk diproses.");
            return;
        }

        System.out.println("Memproses 2 mahasiswa:");
        for (int i = 0; i < 2; i++) {
            if (jumlahDiproses >= 30) {
                break;
            }
            TugasMahasiswa mhs = data[front];
            mhs.tampilkanData();
            front = (front + 1) % max;
            size--;
            jumlahDiproses++;
        }
    }

    public void tampilSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        for (int i = 0; i < size; i++) {
            int index = (front + i) % max;
            data[index].tampilkanData();
        }
    }

    public void tampilDepan() {
        if (size < 2) {
            System.out.println("Kurang dari 2 antrian.");
            return;
        }
        for (int i = 0; i < 2; i++) {
            int index = (front + i) % max;
            data[index].tampilkanData();
        }
    }

    public void tampilBelakang() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
        } else {
            data[rear].tampilkanData();
        }
    }

    public int getJumlahAntrian() {
        return size;
    }

    public int getJumlahDiproses() {
        return jumlahDiproses;
    }

    public int getBelumProses() {
        if (jumlahDiproses >= 30) {
            return 0;
        }
        return 30 - jumlahDiproses;
    }
}
