public class Main {
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        Product p1 = new Product(101, "Laptop", "Electronics", 50000, 10);
        Product p2 = new Product(102, "Mouse", "Accessories", 500, 3);
        Product p3 = new Product(103, "Keyboard", "Accessories", 1000, 4);
        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);
        System.out.println("All Products:");
        dao.viewProducts();
        System.out.println("Searching Product:");
        dao.searchProduct(101);
        System.out.println("Updating Product:");
        Product p4 = new Product(101, "Dell Laptop", "Electronics", 55000, 15);
        dao.updateProduct(p4);
        System.out.println("Updated Product Details:");
        dao.searchProduct(101);
        System.out.println("Low Stock Products:");
        dao.displayLowStockProducts();
        System.out.println("Deleting Product:");
        dao.deleteProduct(103);
        System.out.println("Final Product List:");
        dao.viewProducts();
    }
}