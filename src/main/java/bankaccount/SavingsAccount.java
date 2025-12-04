package bankaccount;

public class SavingsAccount extends BankAccount{

    private double interestRate;

    public SavingsAccount(String ownerName, double balance, double interestRate) {
        super(ownerName, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public String getAccountType() {
        return "SAVINGS";
    }

    @Override
    public String toString() {
        return super.toString()+
                String.format(" - Interest rate: %.2f%%",interestRate*100);
    }
}
