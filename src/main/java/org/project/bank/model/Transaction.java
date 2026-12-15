package org.project.bank.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private static int counter = 1001;
    private String transactionId;
    private TransactionType type; //Deposit, Withdraw, transfer-in, transfer-out, interest
    private TransactionStatus status;
    private double transactionAmount;
    private double updatedBalance;
    private LocalDateTime transactionDateAndTime;
    private final static DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public Transaction(TransactionType type, double updatedBalance, double transactionAmount, TransactionStatus status, LocalDateTime transactionDateAndTime){
        this.transactionId = "T" + counter;
        counter++;
        this.type = type;
        this.status = status;
        this.updatedBalance = updatedBalance;
        this.transactionAmount = transactionAmount;
        this.transactionDateAndTime = transactionDateAndTime;
    }

    private String formatDateAndTime(LocalDateTime localDateTime){
        return localDateTime.format(DTF);
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", type=" + type +
                ", status=" + status +
                ", transactionAmount=" + transactionAmount +
                ", updatedBalance=" + updatedBalance +
                ", transactionDateAndTime=" + formatDateAndTime(transactionDateAndTime) +
                "}\n";
    }
}
