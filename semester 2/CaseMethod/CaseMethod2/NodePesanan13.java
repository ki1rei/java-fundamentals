public class NodePesanan13 {
    Pesanan13 pesanan;
    String namaPembeli;
    NodePesanan13 prev, next;

    public NodePesanan13 (NodePesanan13 prev, Pesanan13 pesanan, String namaPembeli, NodePesanan13 next) {
        this.namaPembeli = namaPembeli;
        this.prev = prev;
        this.next = next;
        this.pesanan = pesanan;
    }
}
