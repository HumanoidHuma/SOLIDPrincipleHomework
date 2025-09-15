package Pages;

import Entities.Basket;
import Entities.Product;
import Entities.ShopRepository;
import Interfaces.ProductRepository;
import Programm.ShopAPP;

import java.util.List;
import java.util.Scanner;

public class MainPage extends PageMenu {

    private static Scanner scanner = new Scanner(System.in);

    public MainPage() {
        this.pageName = "Главная страничка";
        this.menu = new ButtonMenu();

        menu.addButton("Вывод доступных для покупки товаров", MainPage::choiceProduct);
        menu.addButton("Карзина", this::goToBasketPage);
        menu.addButton("Кошелек", this::goToWalletPage);
        menu.addButton("Настройки аккаунта", this::goToAccountPage);
        menu.addButton("Выход", this::exit);
    }


    @Override
    public void run() {
        while (isActive) {
            show();
            menu.chooseButton();
            System.out.println();
        }

//        ShopAPP.getPages().offerLast(new MainPage());
    }

    public static void choiceProduct() {
        ProductRepository repository = ShopRepository.get();

        int start = 0;
        int end = 10;
        while (true) {
            System.out.println();
            showProductDiaposon(repository.getProducts(start, end));

            System.out.println("Введите next(чтобы проссмотреть товары дальше). add(чтобы добавить товар). end(чтобы выйти из этой функции)");
            String input = " ";
            if (scanner.hasNext()) {
                input = scanner.nextLine();
            }

            if ("end".equals(input)) {
                return;
            }

            if ("next".equals(input)) {
                start += 10;
                end += 10;
                continue;
            }

            if ("add".equals(input)) {
                addProductToBasket();
            }
        }
    }

    public static void showProductDiaposon(List<Product> products) {
        System.out.println("ТОВАРЫ В НАЛИЧИИ: ");
        if (products.size() == 0) {
            System.out.println("В магазине пока нет товаров в наличии...");
            System.out.println();
            return;
        }

        for (Product p : products) {
            System.out.println(p);
        }
        System.out.println();
    }

    public static void addProductToBasket() {
        System.out.print("Введите ID товара, которого хотите добавить в карзину: ");
        int id = scanner.nextInt();
        Basket basket = Basket.get();
        basket.addProductById(id);
        System.out.println();
    }

    public void goToBasketPage() {
        exit();
        ShopAPP.getPages().offerLast(new BasketPage());
    }

    public void goToWalletPage() {
        exit();
        ShopAPP.getPages().offerLast(new WalletPage());
    }

    public void goToAccountPage() {
        exit();
        ShopAPP.getPages().offerLast(new AccountPage());
    }
}
