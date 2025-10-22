package org.example;

import org.example.model.Transaction;
import org.example.service.TransactionCSVReader;
import org.example.service.TransactionAnalyzer;
import org.example.service.TransactionReportGenerator;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";

        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        String monthYear = "01-2024";
        int count = TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, count);

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        String startDate = "01-01-2024";
        String endDate = "31-01-2024";
        Transaction maxExpense = TransactionAnalyzer.findMaxExpenseByPeriod(transactions, startDate, endDate);
        Transaction minExpense = TransactionAnalyzer.findMinExpenseByPeriod(transactions, startDate, endDate);
        TransactionReportGenerator.printMaxMinExpenses(maxExpense, minExpense);

        System.out.println("\nСуммарні витрати по категоріях та місяцях:");
        TransactionReportGenerator.printMonthlyCategoryReport(transactions);
    }
}
