package Entities;

import Interfaces.ProductRepository;

import java.util.ArrayList;
import java.util.List;

public class Basket {
    private static Basket instance = null;

    private List<Product> products;
    private int allProductPrice = 0;

    private Basket() {
        products = new ArrayList<>();
    }

    public static Basket get() {
        if (instance == null) instance = new Basket();
        return instance;
    }

    public void addProductById(int id) {
        ProductRepository repository = ShopRepository.get();
        Product product = repository.getProductById(id);

        if (product == null) {
            System.out.println("//** ТОВАР ПО ТАКОМУ ИНДЕКСУ НЕ НАЙДЕН **//");
            return;
        }

        products.add(product);
        allProductPrice += product.getPrice();
        System.out.println("//** ТОВАР ПО ТАКОМУ ИНДЕКСУ ДОБАВЛЕН В КАРЗИНУ **//");
    }

    public void addProduct(Product product) {
        products.add(product);
        allProductPrice += product.getPrice();
    }

    public void buyAll() {
        Wallet wallet = Wallet.get();
        if (allProductPrice > wallet.getBalance()) {
            System.out.println("[SYSTEM]: У ВАС НЕДОСТАТОЧНО СРЕДСТВ НА КОШЕЛЬКЕ! ПОПОЛНИТЕ КОШЕЛЕК");
            return;
        }

        wallet.useBalance(allProductPrice);
        clear();
        System.out.println("[SYSTEM]: ТОВАРЫ УСПЕШНО КУПЛЕНЫ!");
    }

    public void clear() {
        products.clear();
    }

    public List<Product> getProducts() {
        return products;
    }
}
