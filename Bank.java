

import Exceptions.InsufficientFundsException;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, Account> accounts = new HashMap<>();

    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public Account findAccount(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        return acc;
    }

    public void transfer(String fromNo, String toNo, double amount)
            throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive.");
        }
        Account from = findAccount(fromNo);
        Account to = findAccount(toNo);
        from.withdraw(amount);
        to.deposit(amount);
    }
}
