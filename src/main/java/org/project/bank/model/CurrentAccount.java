package org.project.bank.model;

public class CurrentAccount extends Account {

    private final static double INITIAL_DEPOSIT_MIN = 5000;
    private final static float MIN_BALANCE = -10000;
    private final static float INTEREST = 0;
    private final static boolean IS_WITHDRAWAL_LIMIT_PER_TRANSACTION_ENABLED = false;
    private final static double WITHDRAWAL_LIMIT_PER_TRANSACTION = Double.MAX_VALUE;

    private static int counter = 101;

    public CurrentAccount(AccountType type, double balance, String holderName, TransactionType transactionType, TransactionStatus status) {
        super(type, balance, holderName, transactionType, status);
        super.accountId = "CA" + counter;
        counter++;
    }

    public CurrentAccount(Account account){
        super(account);
    }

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


}
