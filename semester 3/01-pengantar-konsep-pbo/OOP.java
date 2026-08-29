class Product {
    private final String itemName;
    private final float price;

    public Product (String itemName, float price) {
        this.itemName = itemName;
        this.price = price;
    }

    public float total(int quantity) {
        return price * quantity;
    }

    public float discount (int quantity) {
        float total = price * quantity;
        if (total >= 100000) {
            return total * 0.10f;
        }else{
            return 0;
        }
    }

    public String getName() {
        return itemName;
    }
}

public class OOP {

    public static void main(String[] args) {

        System.out.println("STRUK BELANJAAN (OOP)");
        System.out.println();

        Product product1 = new Product("Coffee", 120000.0f);
        Product product2 = new Product("Sugar", 30000.0f);
        Product product3 = new Product("Cookie", 10000.0f);

        System.out.println(product1.getName() + ": " + product1.total(3));
        System.out.println(product2.getName() + ": " + product2.total(1));
        System.out.println(product3.getName() + ": " + product3.total(3));
        System.out.println();

        float totalBelanja = product1.total(3) + product2.total(1) + product3.total(3);

        System.out.println("Total Belanja: " + totalBelanja);
        System.out.println("Potongan Diskon: " + discount(totalBelanja));
        System.out.println("Total Setelah Diskon: " + totalFinal(totalBelanja));
    }

    static float discount(float total) {
        if (total >= 100000) {
            return total * 0.10f;
        } else {
            return 0;
        }
    }

    static float totalFinal(float total) {
        return total - discount(total);
    }
}
