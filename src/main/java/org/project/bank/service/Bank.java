package org.project.bank.service;

import org.jetbrains.annotations.NotNull;
import org.project.bank.bankexception.AccountFrozenException;
import org.project.bank.bankexception.AccountNotFoundException;
import org.project.bank.bankexception.FreezeUnfreezeAccountException;
import org.project.bank.bankexception.MoneyTransferFailedException;
import org.project.bank.model.AccountStatus;
import org.project.bank.model.AccountType;
import org.project.bank.model.TransactionStatus;
import org.project.bank.model.TransactionType;
import org.project.bank.model.CurrentAccount;
import org.project.bank.model.SavingAccount;
import org.project.bank.model.Account;
import org.project.bank.model.Transaction;

import static org.project.common.ConsoleDesign.*;

import java.util.*;

public class Bank {
//    private List<Account> accounts = new ArrayList<>();
    private Map<String, Account> accountMap = new HashMap<>();
//        Open account
//        Deposit
//        Withdraw
//        Transfer
//        Account details
//        Mini statement
//        Apply monthly interest (to all accounts that earn interest)
//        List all accounts
//        Freeze / unfreeze account
    public String createAccount(String type, String holderName, double initialDeposit){
        //Ask is Savings or Current account
        Account account;
        if(type.equalsIgnoreCase("current")) {
            account = new CurrentAccount(AccountType.Current, initialDeposit, holderName, TransactionType.DEPOSIT, TransactionStatus.SUCCESS);
        }
        else if(type.equalsIgnoreCase("saving")) {
            account = new SavingAccount(AccountType.Saving, initialDeposit, holderName, TransactionType.DEPOSIT, TransactionStatus.SUCCESS);
        }
        else return "";
        Account prevVal = accountMap.put(account.getAccountId(), account);
        return account.getAccountId();
    }

    public boolean deposit(@NotNull String accountId, double balance) throws AccountNotFoundException, AccountFrozenException{
        Account account = findAccountById(accountId);
        if(account == null) throw new AccountNotFoundException("Account with id " + accountId + " not found..!");
        return account.deposit(balance);
    }

    public boolean withdraw(String type,@NotNull String accountId, double balance) throws
            AccountFrozenException, AccountNotFoundException{
        AccountType accountType;
        if(type.equalsIgnoreCase("saving")){
            accountType = AccountType.Saving;
        }else if(type.equalsIgnoreCase("current")){
            accountType = AccountType.Current;
        }else{
            return false;
        }
        Account account = findAccountById(accountId);
        if(account == null) throw new AccountNotFoundException("Account with id " + accountId + " not found..!");
        account.withdraw(balance);
        return true;
    }

    public boolean transfer(@NotNull String fromAccountId, @NotNull String toAccountId, double transferAmount) throws
            AccountNotFoundException, MoneyTransferFailedException, AccountFrozenException {
        Account fromAccount = findAccountById(fromAccountId);
        Account toAccount = findAccountById(toAccountId);
        if(fromAccount == null){
            throw new AccountNotFoundException(red("Account with id: " + fromAccountId + " not found!"));
        }else if(toAccount == null){
            throw new AccountNotFoundException(red("Account with id: " + toAccountId + " not found!"));
        }else {
            return fromAccount.transfer(toAccount, transferAmount);
        }
    }

    public Account accountDetails(@NotNull String accountId) throws AccountNotFoundException{
        Account account = findAccountById(accountId);
        if(account == null){
            throw new AccountNotFoundException(red("Account with id " + accountId + " not found..!"));
        }
        Account unmodifiableAccount = null;
        if(account.getType() == AccountType.Current){
            unmodifiableAccount = new CurrentAccount(account);
        }else if (account.getType() == AccountType.Saving) {
            unmodifiableAccount = new SavingAccount(account);
        }else return null;
        return unmodifiableAccount;
    }

    public List<Transaction> miniStatement(String accountId) throws AccountNotFoundException{
        Account account = findAccountById(accountId);
        if(account == null) throw new AccountNotFoundException("Account with id: " + underline(accountId) + " Not Found..!");
        return account.provideTransactionHistory();
    }

    public double applyMonthlyInterest(String accountId) throws AccountNotFoundException{
        Account account = findAccountById(accountId);
        if(account == null) throw new AccountNotFoundException("Account with id: " + underline(accountId) + " Not Found..!");
        return account.applyMonthlyInterest();
    }

    public Map<String, Account> getAllAccounts(){
        return Collections.unmodifiableMap(this.accountMap);
    }

    public void freezeOrUnfreezeAccount(String accountId, int choice) throws AccountNotFoundException, FreezeUnfreezeAccountException {
        Account account = findAccountById(accountId);
        if(account == null) throw new AccountNotFoundException("Account with id: " + underline(accountId) + " Not Found..!");
        AccountStatus status = AccountStatus.ACTIVE;
        if(choice == 1) status = AccountStatus.FROZEN;
        else if(choice == 2) status = AccountStatus.ACTIVE;
        account.freezeUnfreezeAccount(status);
    }

    /*public boolean checkAccountCreationEligibility(String accountType, double deposit){
        if(accountType.equalsIgnoreCase("saving")){
            return false;
        }else if(accountType.equalsIgnoreCase("saving")){
            return true;
        }else{
            return false;
        }
    }*/

    private Account findAccountById(@NotNull String accountId){
        return accountMap.get(accountId);
    }


    public Map.Entry<Boolean, Double> checkInitialDeposit(String accountType, double deposit){
        if(accountType.equalsIgnoreCase("current")){
            return Map.entry(deposit >= CurrentAccount.getInitialDepositMin(), CurrentAccount.getInitialDepositMin());
        }else if(accountType.equalsIgnoreCase("saving")){
            return Map.entry(deposit >= SavingAccount.getInitialDepositMin(), SavingAccount.getInitialDepositMin());
        }else{
            return Map.entry(false, -1d);
        }
    }
}
