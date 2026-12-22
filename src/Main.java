public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        Product p1 = new Product();
        p1.setName("Keyboard");
        p1.setCategory("Electronics");
        p1.setPrice(24000.0);
        products[0] = p1;

        products[1] = new Product("Desk Lamp", "Furniture", 12500.0);

        Product p3 = new Product();
        p3.setName("Marker Set");
        p3.setCategory("Stationery");
        p3.setPrice(2200.0);
        products[2] = p3;

        products[3] = new Product("Webcam", "Electronics", 31000.0);

        products[4] = new Product("Water Bottle", "Accessories", 6500.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}