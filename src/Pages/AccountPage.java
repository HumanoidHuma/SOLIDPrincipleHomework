package Pages;

import Entities.Account;
import Programm.ShopAPP;

import java.util.Scanner;

public class AccountPage extends PageMenu {
    private static Scanner scanner = new Scanner(System.in);

    public AccountPage() {
        this.pageName = "Главная страничка аккаунта";
        this.menu = new ButtonMenu();

        menu.addButton("Изменить имя", AccountPage::changeName);
        menu.addButton("Изменить пункт выдачи", AccountPage::changeAddress);
        menu.addButton("Изменить пароль", AccountPage::changePassword);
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

    public static void changeName() {
        System.out.print("Введите новое имя: ");
        String newName = scanner.nextLine();
        Account.get().setName(newName);
        System.out.println("[System]: Имя изменено!");
    }

    public static void changeAddress() {
        System.out.print("Введите новый пункт выдачи: ");
        String newName = scanner.nextLine();
        Account.get().setName(newName);
        System.out.println("[System]: Пункт выдачи изменен!");
    }

    public static void changePassword() {
        System.out.print("Введите новый пароль: ");
        String newName = scanner.nextLine();
        Account.get().setName(newName);
        System.out.println("[System]: Ваш пароль изменен изменен!");
    }
}
