package encapsulationTask14;

public class Main {
    public static void main(String[] args) {
        Product product = new Product();
        product.setProductName("Laptop");
        product.setProductCode("Air 2020");
        product.setPrice(600.0);
        product.applyDiscount(10);

        System.out.println("Product Name: " + product.getProductName());
        System.out.println("Product Code: " + product.getProductCode());
        System.out.println("Price: $" + product.getPrice());
    }
}