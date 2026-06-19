public class App {
    public static void main(String[] args) {

        Product p1 = new Product();
        p1.setId("DEFAULT");
        p1.setName("Sin nombre");
        p1.setPrice(0.0);
        p1.setStock(0);


        Product p2 = new Product("P1", "Laptop", 1200.0, 50);


        p1.setStock(10);
        p1.setPrice(99.99);

        p2.setStock(25);
        p2.setPrice(1100.0);


        System.out.println(p1.getId() + " - " + p1.getName());
        System.out.println(p1.getPrice() + " - " + p1.getStock());

        System.out.println(p2.getId() + " - " + p2.getName());
        System.out.println(p2.getPrice() + " - " + p2.getStock());


        System.out.println(p1);
        System.out.println(p2);
    }
}

