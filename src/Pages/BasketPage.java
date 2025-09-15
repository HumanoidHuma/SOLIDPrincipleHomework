package Pages;

import Entities.Basket;
import Entities.Product;
import Programm.ShopAPP;

import java.util.List;

public class BasketPage extends PageMenu {

    public BasketPage() {
        this.pageName = "Меню карзины";
        this.menu = new ButtonMenu();

        menu.addButton("Показать карззину", BasketPage::showBasket);
        menu.addButton("Оплатить всю карзину", BasketPage::payAllBasket);
        menu.addButton("Очистить всю карзину", BasketPage::clearBasket);
        menu.addButton("Выход", this::exit);
    }

    @Override
    public void run() {
        while (isActive) {
            show();
            menu.chooseButton();
            System.out.println();
        }

        ShopAPP.getPages().offerLast(new MainPage());
    }

    public static void showBasket() {
        System.out.println("[SYSTEM]: Ваша карзина: ");

        Basket basket = Basket.get();
        List<Product> basketProducts = basket.getProducts();
        if (basketProducts.size() == 0) {
            System.out.println("[SYSTEM]: У вас пока нет товаров в карзине!");
            return;
        }
        for (Product p : basketProducts) {
            System.out.println(p);
        }
    }

    public static void payAllBasket() {
        Basket basket = Basket.get();
        if (basket.getProducts().size() == 0) {
            System.out.println("[SYSTEM]: У вас нет товаров в карзине для покупки!");
            return;
        }

        basket.buyAll();
    }

    public static void clearBasket() {
        Basket basket = Basket.get();
        basket.clear();
        System.out.println("[SYSTEM]: Корзина очищена!");
    }
}
