package bankTransactionAnalyser.lib;

import bankTransactionAnalyser.InvalidTransactionException;
import bankTransactionAnalyser.Transaction;

public class Validate{
    public static void validateTransaction(Transaction transaction) throws InvalidTransactionException {
        if (transaction.getAmount() <= 0) {
            throw new InvalidTransactionException(
                "Invalid amount for account " + transaction.getAccountNumber()
                + ": " + transaction.getAmount());
        }
    }
}