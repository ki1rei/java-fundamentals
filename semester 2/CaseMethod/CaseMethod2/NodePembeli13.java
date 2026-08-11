public class NodePembeli13 {
    int nomorAntrian;
    Pembeli13 pembeli;
    NodePembeli13 prev, next;

    public NodePembeli13 (NodePembeli13 prev, int nomorAntrian, Pembeli13 pembeli, NodePembeli13 next){
        this.next = next;
        this.prev = prev;
        this.pembeli = pembeli;
        this.nomorAntrian = nomorAntrian;  
    }
}
