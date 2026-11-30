public class CreditAccount extends Account {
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
