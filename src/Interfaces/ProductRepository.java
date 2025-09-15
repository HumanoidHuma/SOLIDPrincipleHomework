package Interfaces;

import Entities.Product;

import java.util.List;

public interface ProductRepository {
    void addProduct(Product product);

    Product getProductById(int id);

    List<Product> getProducts(int start, int end);
}
