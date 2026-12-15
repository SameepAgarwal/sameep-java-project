package org.project.bank.model;

public enum AccountType {
    Saving, Current
}
/*
public enum AccountTypeJi {
    SAVINGS("Savings", 1000, 50_000),
    CURRENT("Current", 5000, 2_00_000);

    private final String label;
    private final double minBalance;
    private final double perTransactionLimit;

    AccountType(String label, double minBalance, double perTransactionLimit) {
        this.label = label;
        this.minBalance = minBalance;
        this.perTransactionLimit = perTransactionLimit;
    }

    public String getLabel()                { return label; }
    public double getMinBalance()           { return minBalance; }
    public double getPerTransactionLimit()  { return perTransactionLimit; }
}

public enum TransactionTypeJi {
    DEPOSIT("Deposit") {
        @Override
        public double apply(double balance, double amount) {
            return balance + amount;
        }
    },
    WITHDRAW("Withdrawal") {
        @Override
        public double apply(double balance, double amount) {
            if (amount > balance) throw new IllegalArgumentException("Insufficient funds");
            return balance - amount;
        }
    },
    TRANSFER("Transfer") {
        @Override
        public double apply(double balance, double amount) {
            return WITHDRAW.apply(balance, amount); // sender side
        }
    };

    private final String label;

    TransactionType(String label) { this.label = label; }

    public String getLabel() { return label; }

    public abstract double apply(double balance, double amount);
}*/
