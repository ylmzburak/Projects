package bankaccount;

import java.util.List;
import java.util.Scanner;

public class BankAccountRunner {
    public static void main(String[] args) {

        CrudRepository<BankAccount, Long> repository = new InMemoryAccountRepository<>();
        AccountService accountService = new AccountService(repository);

        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1:
                    createSavingsAccount(scanner,accountService);
                    break;
                case 2:
                    createCheckingAccount(scanner,accountService);
                    break;
                case 3:
                    listAccounts(accountService);
                    break;
                case 4:
                    deposit(scanner,accountService);
                    break;
                case 5:
                    withdram(scanner,accountService);
                    break;
                case 6:
                    updateOwner(scanner,accountService);
                    break;
                case 7:
                    deleteAccount(scanner,accountService);
                    break;
                case 0:
                    System.out.println("Exiting application. Goodbye!");
                    running=false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again!!!");
            }

        }

    }//main

    private static void printMenu() {
        System.out.println("=== Simple Banking Application ===");
        System.out.println("1 - Create Savings Account");
        System.out.println("2 - Create Checking Account");
        System.out.println("3 - List All Account");
        System.out.println("4 - Deposit");
        System.out.println("5 - Withdraw");
        System.out.println("6 - Update Account Owner Name");
        System.out.println("7 - Delete Account");
        System.out.println("0 - Exit");
    }

    // ---- Menu handlers ----

    private static void createSavingsAccount(Scanner scanner, AccountService service){
        System.out.println("--- Create Savings Account ---");
        String ownerName = readString(scanner, "Owner Name: ");
        double initialBalance = readDouble(scanner, "Initial Balance: ");
        double interestRate = readDouble(scanner, "Interest Rate (e.g. 0.05 for %5): ");
        
        BankAccount account = service.createSavingsAccount(ownerName, initialBalance, interestRate);
        System.out.println("Created savings account with id: " + account.getId());
    }

    private static void createCheckingAccount(Scanner scanner, AccountService service){
        System.out.println("--- Create Checking Account ---");
        String ownerName = readString(scanner, "Owner Name: ");
        double initialBalance = readDouble(scanner, "Initial Balance: ");
        double overdraftLimit = readDouble(scanner, "Overdraft Limit: ");

        BankAccount account = service.createSavingsAccount(ownerName, initialBalance, overdraftLimit);
        System.out.println("Created savings account with id: " + account.getId());
    }

    private static void listAccounts(AccountService service) {
        System.out.println("--- List of Accounts ---");
        List<BankAccount> accounts = service.listAllAccouts();
        if(accounts.isEmpty()) {
            System.out.println("No accounts found.");
        }else {
            for (BankAccount account : accounts) {
                System.out.println(account);
            }
        }
    }

    private static void deposit(Scanner scanner, AccountService service) {
        System.out.println("--- Deposit ---");
        long id = readLong(scanner, "Account ID: ");
        double amount = readDouble(scanner, "Amount: ");

        try {
            boolean ok = service.deposit(id, amount);
            if (ok) {
                System.out.println("Deposit successful...");
            } else {
                System.out.println("Account not found!!!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void withdram(Scanner scanner, AccountService service) {
        System.out.println("--- Withdraw ---");
        long id = readLong(scanner, "Account ID: ");
        double amount = readDouble(scanner, "Amount: ");

        try {
            boolean ok = service.withdraw(id, amount);
            if (ok) {
                System.out.println("Withdrawal successful...");
            } else {
                System.out.println("Account not found!!!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static void updateOwner(Scanner scanner, AccountService service) {
        System.out.println("--- Update Owner Name ---");
        long id = readLong(scanner, "Account id: ");
        String newName = readString(scanner, "New owner name: ");

        boolean ok = service.updateOwnerName(id, newName);
        if (ok) {
            System.out.println("Owner name updated.");
        } else {
            System.out.println("Account not found.");
        }
    }

    private static void deleteAccount(Scanner scanner, AccountService service) {
        System.out.println("--- Delete Account ---");
        long id = readLong(scanner, "Account ID");

        boolean ok = service.deleteAccount(id);
        if (ok) {
            System.out.println("Account deleted...");
        } else {
            System.out.println("Account not found!!!");
        }
    }

    //--- Input helpers

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!!!");
            }
        }
    }

    private static long readLong(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = scanner.nextLine();
            try {
                return Long.parseLong(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!!!");
            }
        }
    }


    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = scanner.nextLine();
            try {
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid decimal number!!!");
            }
        }
    }

    private static String readString(Scanner scanner, String prompt) {
        System.out.println(prompt);
        return scanner.nextLine();
    }



}//class
