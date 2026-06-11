import bankTransactionAnalyser.InvalidTransactionException;
import bankTransactionAnalyser.Transaction;
import bankTransactionAnalyser.lib.Validate;

import java.util.*;
import java.util.stream.Collectors;

public class App{
    public static void main(String[] args){
        List<Transaction> transactions = Arrays.asList(
                new Transaction("101", "DEPOSIT", 1000),
                new Transaction("102", "WITHDRAW", 500),
                new Transaction("103", "DEPOSIT", -100),
                new Transaction("104", "WITHDRAW", 700),
                new Transaction("105", "DEPOSIT", 1500),
                new Transaction("106", "WITHDRAW", 0),
                new Transaction("107", "DEPOSIT", 2500),
                new Transaction("108", "WITHDRAW", 900),
                new Transaction("109", "DEPOSIT", 1200),
                new Transaction("110", "WITHDRAW", -50)
        );
        List<Transaction> validTransaction = new ArrayList<>();
        for(Transaction transaction: transactions){
            try {
                Validate.validateTransaction(transaction);
                validTransaction.add(transaction);
            } catch (InvalidTransactionException e) {
                System.out.println("Skipped: " + e.getMessage());
            }
        }

        double totalDeposit = validTransaction.stream()
                .filter(t -> t.getType().equals("DEPOSIT"))
                .mapToDouble(t -> t.getAmount()).sum();

        double totalWithdrawal = validTransaction.stream()
                .filter(t -> t.getType().equals("WITHDRAW"))
                .mapToDouble(t -> t.getAmount()).sum();

        Transaction highestTransaction = validTransaction.stream()
                .max(Comparator.comparingDouble(t -> t.getAmount()))
                .orElse(null);

        Map<String, List<Transaction>> groupedTransaction = validTransaction.stream()
                .collect(Collectors.groupingBy(t -> t.getType()));


        System.out.println("Total Deposits: " + totalDeposit);
        System.out.println("Total Withdrawals: " + totalWithdrawal);

        System.out.println("Highest Transaction:");
        System.out.println(highestTransaction);

        System.out.println("Grouped Transactions:");
        groupedTransaction.forEach((type, list) -> {
            System.out.println(type + " -> " + list.stream().map(t -> t.getAccountNumber()).toList());
        });
    }
}