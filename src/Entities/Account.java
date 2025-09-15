package Entities;

public class Account {
    private static Account instance = null;

    private String name;
    private String password;
    private String address;

    public Account(String name, String password, String address) {
        this.name = name;
        this.password = password;
        this.address = address;

        instance = this;
    }

    public static Account get() {
        return instance;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String newAddress) {
        address = newAddress;
    }
}