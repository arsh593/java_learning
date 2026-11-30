import java.util.Objects;

public class Account {
    private String number;
    private String owner;
    private double balance;

    public Account(String number, String owner, double balance) {
        this.number = number;
        this.owner = owner;
        this.balance = balance;
    }

    public String getDescription() {
        return "Счёт " + number + ", владелец: " + owner + ", баланс: " + balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            return true;
        }

        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            return true;
        }

        return false;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return getDescription();
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Account account)) {
            return false;
        }

        return Objects.equals(this.number, account.number);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }

}
