package bankaccount;

public abstract class BankAccount {

    private long id;
    private String ownerName;
    private double balance;

    public BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if(amount<=0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        setBalance(getBalance()+amount);
    }

    // Can be overridden in subclasses (polymorphism)
    public void withdraw(double amount) {
        if (amount<=0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (getBalance()<amount) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        setBalance(getBalance()+amount);
    }

    public abstract String getAccountType();

    @Override
    public String toString() {
        return String.format("[%d] %s - Owner: %s - Balance: %2f",
                id,getAccountType(),ownerName,balance);
    }
}

