package bankaccount;

import java.util.List;

public class AccountService {

    private final CrudRepository<BankAccount, Long> repository;

    public AccountService(CrudRepository<BankAccount, Long> repository) {
        this.repository = repository;
    }

    //CREATE
    public BankAccount createSavingsAccount(String ownerName, double initialBalance, double interestRate ) {
        BankAccount account = new SavingsAccount(ownerName, initialBalance, interestRate);
        return repository.create(account);
    }

    public BankAccount createCheckingAccount(String ownerName, double initialBalance, double overdraftLimit) {
        BankAccount account = new ChechkingAccount(ownerName, initialBalance, overdraftLimit);
        return repository.create(account);
    }

    //READ
    public BankAccount findAccountById(long id) {
        return repository.findById(id);
    }

    public List<BankAccount> listAllAccouts() {
        return repository.findAll();
    }

    //UPDATE
    public boolean updateOwnerName(long id, String newOwnerName) {// You could add more update methods (e.g., interest rate, overdraft) if you want.
        BankAccount account = repository.findById(id);
        if (account == null) {
            return false;
        }
        account.setOwnerName(newOwnerName);
        repository.update(account);
        return true;
    }
    // You could add more update methods (e.g., interest rate, overdraft) if you want.

    //DELETE
    public boolean deleteAccount(long id) {
        return repository.deleteById(id);
    }

    //OPERATIONS
    public boolean deposit(long id, double amount) {
        BankAccount account = repository.findById(id);
        if (account == null) {
            return false;
        }
        account.deposit(amount);
        repository.update(account);
        return true;
    }

    public boolean withdraw(long id, double amount) {
        BankAccount account = repository.findById(id);
        if (account == null) {
            return false;
        }
        account.withdraw(amount);// may throw IllegalArgumentException
        repository.update(account);
        return true;
    }

}
