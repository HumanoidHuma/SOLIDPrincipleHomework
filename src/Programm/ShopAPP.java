package Programm;

import Pages.AccountRegistrationPage;
import Pages.PageMenu;

import java.util.ArrayDeque;
import java.util.Deque;

public class ShopAPP {
    private static Deque<PageMenu> pages = new ArrayDeque<>();

    public static void main(String[] agrs) {
        runProgramm();
    }

    public static void runProgramm() {
        pages.offerLast(new AccountRegistrationPage());

        while (!pages.isEmpty()) {
            PageMenu nextPage = pages.pollLast();
            nextPage.run();
        }
    }

    public static Deque<PageMenu> getPages() {
        return pages;
    }
}
