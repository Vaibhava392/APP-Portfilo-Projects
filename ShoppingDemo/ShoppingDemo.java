public class ShoppingDemo {
    public static void main(String[] args) {
        Customer customer = new Customer("Amit", "amit@gmail.com");

        Product product1 = new Product("Laptop", 50000);
        Product product2 = new Product("Mobile", 15000);
        Product product3 = new Product("Mouse", 500);

        Order order1 = new Order("ORD123");
        order1.addProduct(product1);
        order1.addProduct(product2);

        Order order2 = new Order("ORD124");
        order2.addProduct(product3);

        customer.placeOrder(order1);
        customer.placeOrder(order2);

        customer.showCustomerOrders();
    }
}