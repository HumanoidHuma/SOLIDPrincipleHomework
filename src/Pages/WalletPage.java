package Pages;

import Entities.Wallet;
import Programm.ShopAPP;

import java.util.Scanner;

public class WalletPage extends PageMenu {

    public WalletPage() {
        this.pageName = "Меню кошелька";
        this.menu = new ButtonMenu();

        menu.addButton("Посмотреть баланс", WalletPage::showBalance);
        menu.addButton("Пополнить баланс", WalletPage::addBalance);
        menu.addButton("Выход", this::exit);
    }


    @Override
    public void run() {
        while (isActive) {
            show();
            menu.chooseButton();
        }

        ShopAPP.getPages().offerLast(new MainPage());
    }

    public static void showBalance() {
        Wallet wallet = Wallet.get();
        System.out.println("[System]: Ваш баланс " + wallet.getBalance() + "!");
        System.out.println();
    }

    public static void addBalance() {
        Wallet wallet = Wallet.get();
        System.out.print("Введите на какую сумма пополнить кошелек: ");
        Scanner scanner = new Scanner(System.in);
        int addedBalance = scanner.nextInt();
        wallet.addBalance(addedBalance);
        System.out.println("[System]: ваш баланс пополнен на " + addedBalance + " рублей!");
        System.out.println("[System]: Текущий баланс " + wallet.getBalance() + "!");
        System.out.println();
    }
}
