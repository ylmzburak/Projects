package bankaccount;

public class ChechkingAccount extends BankAccount{

    private double overDraftLimit;

    public ChechkingAccount(String ownerName, double balance, double overDraftLimit) {
        super(ownerName, balance);
        this.overDraftLimit = overDraftLimit;
    }

    public double getOverDraftLimit() {
        return overDraftLimit;
    }

    public void setOverDraftLimit(double overDraftLimit) {
        this.overDraftLimit = overDraftLimit;
    }

    @Override
    public String getAccountType() {
        return "CHECKING";
    }

    // Polymorphic behavior: allows overdraft up to limit


    @Override
    public void withdraw(double amount) {
        if (amount<=0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        double available = getBalance()+getOverDraftLimit();
        if (available<amount) {
            throw new IllegalArgumentException("Insufficient balance (including overdraft)");
        }
        setBalance(getBalance()-amount);
    }

    @Override
    public String toString() {
        return super.toString()+
                String.format(" - Overdraft limit: %.2f", overDraftLimit);
    }
}
