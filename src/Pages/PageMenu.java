package Pages;

public abstract class PageMenu {
    protected boolean isActive = true;
    protected String pageName;
    protected ButtonMenu menu;

    public void show() {
        System.out.println();
        System.out.println("/////////////////////////////////////////////////////////////");
        System.out.println(pageName);
        menu.showMenu();
        System.out.println();
        System.out.println("/////////////////////////////////////////////////////////////");
        System.out.println();
    }

    abstract public void run();

    public void exit() {
        isActive = false;
    }
}