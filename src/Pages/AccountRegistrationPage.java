package Pages;

import Entities.Account;
import Programm.ShopAPP;

import java.util.Scanner;

public class AccountRegistrationPage extends PageMenu {

    public AccountRegistrationPage() {
        this.pageName = "Окно регистрации";
        this.menu = new ButtonMenu();
    }

    public void registration() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите свое имя: ");
        String name = scanner.nextLine();
        System.out.println("Введите свой пароль: ");
        String password = scanner.nextLine();
        System.out.println("Введите адресс пункта выдачи: ");
        String address = scanner.nextLine();

        Account account = new Account(name, password, address);
        System.out.println();
        System.out.println("Добро пожаловать, " + name + "!");
        System.out.println();
    }

    @Override
    public void show() {
        System.out.println("/////////////////////////////////////////////////////////////");
        System.out.println(pageName);
        System.out.println("Пожалуйста, перед входом в приложение зарегестрируйтесь!");
        System.out.println("/////////////////////////////////////////////////////////////");
    }

    @Override
    public void run() {
        show();

        registration();

        ShopAPP.getPages().offerLast(new MainPage());
    }
}