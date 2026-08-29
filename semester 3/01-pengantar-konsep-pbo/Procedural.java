public class Procedural {
    public static void main(String[] args) {
        String itemName1 = "Coffee";
        float price1 = 120000.0f;
        int quantity1 = 3;

        String itemName2 = "Sugar";
        float price2 = 30000.0f;
        int quantity2 = 1;

        String itemName3 = "Cookie";
        float price3 = 10000.0f;
        int quantity3 = 3;

        System.out.println("STRUK BELANJAAN (PROCEDURAL)");
        System.out.println();

        System.out.println(itemName1 + ": " + total(price1, quantity1));
        System.out.println(itemName2 + ": " + total(price2, quantity2));
        System.out.println(itemName3 + ": " + total(price3, quantity3));
        System.out.println();

        float totalBelanja = total(price1, quantity1) + total(price2, quantity2) + total(price3, quantity3);

        System.out.println("Total Belanja: " + totalBelanja);
        System.out.println("Potongan Diskon: " + discount(totalBelanja));
        System.out.println("Total Setelah Diskon: " + totalFinal(totalBelanja));
    }

    static float total(float price, int quantity) {
        return price * quantity;
    }

    static float discount (float total) {
        if(total >= 100000) {
            return total *0.10f;
        }else{
            return 0;
        }
    }

    static float totalFinal(float total) {
        return total - discount(total);
    }
}
