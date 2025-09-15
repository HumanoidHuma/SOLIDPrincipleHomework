package Entities;

public class Product {
    private static int noUsagesId = 0;

    int id;
    String productName;
    int price;

    public Product(String productName, int price) {
        this.id = noUsagesId;
        this.productName = productName;
        this.price = price;

        noUsagesId++;
    }

    public int getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return productName + " (" + price + "). ID=" + id;
    }
}
