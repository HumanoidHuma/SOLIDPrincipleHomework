package Entities;

public class Wallet {
    private static Wallet instance = null;

    private int balance = 0;

    private Wallet() {

    }

    public static Wallet get() {
        if (instance == null) instance = new Wallet();
        return instance;
    }

    public void addBalance(int value) {
        balance += value;
    }

    public int useBalance(int value) {
        if (value > balance) {
            return 0;
        }
        balance -= value;
        return value;
    }

    public int getBalance() {
        return balance;
    }
}
