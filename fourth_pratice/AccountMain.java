public class AccountMain {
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
}
