package Entities;

import Interfaces.ProductRepository;

import java.util.ArrayList;
import java.util.List;

public class ShopRepository implements ProductRepository {
    private static ShopRepository instance = null;

    private static List<Product> products = new ArrayList<>();

    private ShopRepository() {

    }

    public static ShopRepository get() {
        if (instance == null) instance = new ShopRepository();
        return instance;
    }


    @Override
    public void addProduct(Product product) {
        products.add(product);
    }

    @Override
    public Product getProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static List<Product> getProductsFromStartToEndIndex(int start, int end) {
        List<Product> subList = new ArrayList<>();
        for (int i = start; i < end && i < products.size(); i++) {
            subList.add(products.get(i));
        }

        return subList;
    }

    @Override
    public List<Product> getProducts(int start, int end) {
        return getProductsFromStartToEndIndex(start, end);
    }
}
