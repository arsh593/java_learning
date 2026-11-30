public class SavingsAccount extends Account {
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
