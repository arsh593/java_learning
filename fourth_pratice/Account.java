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

    public static void main(String[] args) {
        Account bank = new BankAccount("001", "Артём", 500, 10);
        Account savings = new SavingsAccount("002", "Артём", 1000, 5);
        Account credit = new CreditAccount("003", "Артём", 200, 3000);
        Account bank2 = new BankAccount("004", "Иван", 800, 10);
        Account savings2 = new SavingsAccount("005", "Мария", 1500, 5);
        Account credit2 = new CreditAccount("006", "Анна", 400, 3000);

        System.out.println(bank.getDescription());
        System.out.println(savings);
        System.out.println(credit.getDescription());
        System.out.println(bank.deposit(100));
        System.out.println(bank.withdraw(50));
        System.out.println(bank.withdraw(700));
        System.out.println(bank.getDescription());

        double totalBalance = 0;
        Account[] accounts = {bank, savings, credit, bank2, savings2, credit2};

        for (int i = 0; i < accounts.length; i++) {
            Account account = accounts[i];
            System.out.println(account.toString());
            totalBalance = totalBalance + account.getBalance();
        }
        System.out.println("Общий баланс: " + totalBalance);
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

class BankAccount extends Account {
    private double monthlyFee;

    public BankAccount(String number, String owner, double balance, double monthlyFee) {
        super(number, owner, balance);
        this.monthlyFee = monthlyFee;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", комиссия в месяц: " + monthlyFee;
    }
}

class CreditAccount extends Account {
    private double creditLimit;

    public CreditAccount(String number, String owner, double balance, double creditLimit) {
        super(number, owner, balance);
        this.creditLimit = creditLimit;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", кредитный лимит: " + creditLimit;
    }
}

class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String number, String owner, double balance, double interestRate) {
        super(number, owner, balance);
        this.interestRate = interestRate;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", ставка: " + interestRate + "%";
    }
}


