public class BankAccount extends Account {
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