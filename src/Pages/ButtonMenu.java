package Pages;

import Interfaces.Command;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ButtonMenu {
    private static Scanner scanner = new Scanner(System.in);

    private List<String> buttonNames = new ArrayList<>();
    private List<Command> buttonCommands = new ArrayList<>();

    public ButtonMenu(List<String> buttonNames, List<Command> buttonCommands) {
        this.buttonNames = buttonNames;
        this.buttonCommands = buttonCommands;
    }

    public ButtonMenu() {
    }

    public void addButton(String buttonName, Command buttonCommand) {
        buttonNames.add(buttonName);
        buttonCommands.add(buttonCommand);
    }

    public void showMenu() {
        for (int i = 0; i < buttonCommands.size(); i++) {
            System.out.println((i + 1) + ". " + buttonNames.get(i));
        }
    }

    public void chooseButton() {
        System.out.println("Выберите функционал: ");
        int commandIndex = scanner.nextInt() - 1;
        buttonCommands.get(commandIndex).execute();
    }
}
