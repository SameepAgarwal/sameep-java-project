package org.project.bank.model;

public class SavingAccount extends Account {

    private final static double INITIAL_DEPOSIT_MIN = 1000;
    private final static float MIN_BALANCE = 1000;
    private final static float INTEREST = 4;
    private final static boolean IS_WITHDRAWAL_LIMIT_PER_TRANSACTION_ENABLED = true;
    private final static double WITHDRAWAL_LIMIT_PER_TRANSACTION = 50000;

    private static int counter = 101;

    public static double getInitialDepositMin(){
        return INITIAL_DEPOSIT_MIN;
    }

    public static float getInterestRate() {
        return INTEREST;
    }

    public static float getMinBalance() {
        return MIN_BALANCE;
    }

    public static boolean isIsWithdrawalLimitPerTransactionEnabled(){
        return IS_WITHDRAWAL_LIMIT_PER_TRANSACTION_ENABLED;
    }

    public static double getWithdrawalLimitPerTransaction(){
        return WITHDRAWAL_LIMIT_PER_TRANSACTION;
    }

    public SavingAccount(AccountType type, double balance, String holderName, TransactionType transactionType, TransactionStatus status) {
        super(type, balance, holderName, transactionType, status);
        super.accountId = "SA" + counter;
        counter++;
    }

    public SavingAccount(Account account){
        super(account);
    }
}
