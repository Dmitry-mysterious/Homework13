public static void separator() {
    System.out.println("----------------------");
}

void main() {
    Product product1 = new Product(22, "milk", 100, "animal-product");
    Product product2 = new Product(25, "eggs", 120, "animal-product");

    System.out.println("product1 = " + product1);
    System.out.println("product2 = " + product2);

    separator();

    System.out.println("product1.equals(product2) = " + product1.equals(product2));
    System.out.println("product2.equals(product1) = " + product2.equals(product1));

    separator();

    Product[] basket = new Product[] {product1, product2};

    Order order1 = new Order("Anton", basket);
    Order order2 = new Order("Anton", basket);

    System.out.println(order1);
    System.out.println(order2);

    separator();

    System.out.println("order1.equals(order2) = " + order1.equals(order2));
    System.out.println("order2.equals(order1) = " + order2.equals(order1));
}
