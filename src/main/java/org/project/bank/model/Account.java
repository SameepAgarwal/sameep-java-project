package org.project.bank.model;

import org.jetbrains.annotations.NotNull;
import org.project.bank.bankexception.AccountFrozenException;
import org.project.bank.bankexception.FreezeUnfreezeAccountException;
import org.project.bank.bankexception.MoneyTransferFailedException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import static org.project.common.ConsoleDesign.*;


public abstract class Account {
    protected String accountId;
    private AccountType type;
    private double balance;
    private String holderName;
    private AccountStatus status; //ACTIVE/FROZEN
    private List<Transaction> transactionHistory = new ArrayList<>();

    public String getAccountId() {
        return accountId;
    }

    public Account(Account account){
        this.accountId = account.accountId;
        this.type = account.type;
        this.balance = account.balance;
        this.holderName = account.holderName;
        this.status = account.status;
        this.transactionHistory = Collections.unmodifiableList(account.transactionHistory);
    }

    public Account(AccountType type, double balance, String holderName, TransactionType transactionType, TransactionStatus status){
        this.type = type;
        this.balance = balance;
        this.holderName = holderName;
        this.status = AccountStatus.ACTIVE;
        this.transactionHistory.add(new Transaction(transactionType, balance, balance, status, LocalDateTime.now()));
    }

    public AccountType getType(){
        return this.type;
    }

    public void withdraw(double withdrawAmount) throws AccountFrozenException{
        if(this.status == AccountStatus.FROZEN){
            throw new AccountFrozenException("Account with id: " + underline(accountId) + " is Frozen... Can not withdraw..!");
        }
        if(this.type == AccountType.Current){
            if(withdrawAmount > CurrentAccount.getWithdrawalLimitPerTransaction()){
                // not able to withdraw, Limit reached
                return;
            }
            if(this.balance - withdrawAmount < CurrentAccount.getMinBalance()){
                // not able to withdraw, more than allowed limit withdrawal
                return;
            }
            double updatedAmount = this.balance - withdrawAmount;
            this.balance = updatedAmount;
            this.transactionHistory.add(new Transaction(TransactionType.WITHDRAW, updatedAmount, withdrawAmount, TransactionStatus.SUCCESS, LocalDateTime.now()));
        }else if(this.type == AccountType.Saving){
            if(withdrawAmount > SavingAccount.getWithdrawalLimitPerTransaction()){
                // not able to withdraw, Limit reached
                return;
            }
            if(this.balance - withdrawAmount < SavingAccount.getMinBalance()){
                // not able to withdraw, more than allowed limit withdrawal
                return;
            }
            double updatedAmount = this.balance - withdrawAmount;
            this.balance = updatedAmount;
            this.transactionHistory.add(new Transaction(TransactionType.WITHDRAW, updatedAmount, withdrawAmount, TransactionStatus.SUCCESS, LocalDateTime.now()));
        }
    }

    public boolean deposit(double depositAmount) throws AccountFrozenException{
        if(this.status == AccountStatus.FROZEN){
            throw new AccountFrozenException("Account is Frozen, We can not proceed with current Deposit...!");
        }
        double updatedAmount = this.balance + depositAmount;
        this.balance = updatedAmount;
        this.transactionHistory.add(new Transaction(TransactionType.DEPOSIT, updatedAmount ,depositAmount, TransactionStatus.SUCCESS, LocalDateTime.now()));
        return true;
    }

    public boolean transfer(@NotNull Account toAccount, double transferAmount) throws
            MoneyTransferFailedException, AccountFrozenException{
        if(this.equals(toAccount)){
            throw new MoneyTransferFailedException(red("Can not perform transfer between same accounts."));
        }
        if(this.status == AccountStatus.FROZEN){
            throw new AccountFrozenException(red("Account with id: " + underline(this.accountId) + " is frozen"));
        }
        if (toAccount.status == AccountStatus.FROZEN){
            throw new AccountFrozenException(red("Account with id: " + underline(toAccount.accountId) + " is frozen"));
        }
        if(this.type == AccountType.Current){
            //Current Account

        }else {
            //Saving Account
        }
        if(checkIfTransactionFeasible(this.type, this.balance, transferAmount)){
            //write code for an account where money is debited....
            //write code for an account where money is credited....
            //transferOut(this, transferAmount);
            updateTransactionInAccount(this, transferAmount, TransactionType.TRANSFER_OUT);
            updateTransactionInAccount(toAccount, transferAmount, TransactionType.TRANSFER_IN);
            return true;
        }
        return false;
    }

    private boolean checkIfTransactionFeasible(AccountType accountType, double currentBalance , double transactionAmount){
        if(accountType == AccountType.Current){
            return ((CurrentAccount.getWithdrawalLimitPerTransaction() >= transactionAmount) &&
                    (currentBalance - transactionAmount >= CurrentAccount.getMinBalance()));

        }else if (accountType == AccountType.Saving){
            return  ((SavingAccount.getWithdrawalLimitPerTransaction() >= transactionAmount) &&
                    (currentBalance - transactionAmount >= SavingAccount.getMinBalance()));
        }
        return false;
    }

    public List<Transaction> provideTransactionHistory(){
        return Collections.unmodifiableList(this.transactionHistory);
    }

    public double applyMonthlyInterest(){
        float interest = 0;
        double currentBalance = this.balance, mountlyInterest = 0;
        switch (this.type){
            case Saving -> {
                interest = SavingAccount.getInterestRate();
            }

            case Current -> {
                interest = CurrentAccount.getInterestRate();
            }
        }
        mountlyInterest = (currentBalance*interest)/(100*12);
        updateTransactionInAccount(this, mountlyInterest, TransactionType.INTEREST);
        return mountlyInterest;
    }

    public void freezeUnfreezeAccount(AccountStatus accountStatus) throws FreezeUnfreezeAccountException {
        if(this.status == accountStatus) throw new FreezeUnfreezeAccountException("Account already in " + this.status + " status...!");
        this.status = accountStatus;
    }

    private boolean updateTransactionInAccount(Account account, double transactionAmount, TransactionType transactionType){
        double updatedBalance = account.balance - transactionAmount;
        account.balance = updatedBalance;
        Transaction transaction = new Transaction(transactionType,updatedBalance,transactionAmount, TransactionStatus.SUCCESS, LocalDateTime.now());
        account.transactionHistory.add(transaction);
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;  // same obj
        if(!(obj instanceof Account)) return false;  //different object
        Account other = (Account) obj;
        return this.accountId.equals(other.accountId);  // same account id
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.accountId);    // same fields are equal
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountId='" + underline(accountId) + '\'' +
                ", type=" + underline(String.valueOf(type)) +
                ", balance=" + underline(String.valueOf(balance)) +
                ", holderName='" + underline(holderName) + '\'' +
                ", status='" + underline(String.valueOf(status)) + '\'' +
                ", \ntransactionHistory=" + transactionHistory +
                '}';
    }
}
