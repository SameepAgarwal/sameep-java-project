package org.project.bank;

import org.project.bank.bankexception.AccountFrozenException;
import org.project.bank.bankexception.AccountNotFoundException;
import org.project.bank.bankexception.FreezeUnfreezeAccountException;
import org.project.bank.bankexception.MoneyTransferFailedException;
import org.project.bank.model.Account;
import org.project.bank.service.Bank;
import org.project.bank.model.Transaction;
import org.project.common.InputMethods;

import java.util.List;
import java.util.Map;

import static org.project.common.ConsoleDesign.*;

public class BankingSystem {

    private Bank bankObj;
    public BankingSystem(){
        this.bankObj = new Bank();
    }

    public void manageBank(){
        /*  Menu (loops until Exit)
        Open account
        Deposit
        Withdraw
        Transfer
        Account details
        Mini statement
        Apply monthly interest (to all accounts that earn interest)
        List all accounts
        Freeze / unfreeze account
        Exit*/
        String prompt = "=".repeat(30)+"\n" +
                "MENU:\n" +
                "Press 1: Open Account " + underline("working") +  "\n" +
                "Press 2: Deposit Money " + underline("working") +  "\n" +
                "Press 3: Withdraw Money " + underline("working") +  "\n" +
                "Press 4: Transfer Money " + underline("working") +  "\n" +
                "Press 5: Account Details " + underline("working") +  "\n" +
                "Press 6: Mini Statement " + underline("working") +  "\n" +
                "Press 7: Apply monthly interest (to all accounts that earn interest) " + underline("working") +  "\n" +
                "Press 8: List All Accounts" + underline("working") +  "\n" +
                "Press 9: Freeze / unfreeze account\n" +
                "Press 0: Exit\n" +
                "Enter your Choice";
        boolean playAgain = true;
        do {
            int choice = InputMethods.readIntInput(prompt, 1, 9, 0);
            switch (choice){
                case 1 -> openBankAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> transferMoney();
                case 5 -> showAccountDetailsById();
                case 6 -> miniStatement();
                case 7 -> applyMonthlyInterest();
                case 8 -> showAllAccount();
                case 9 -> freezeUnfreezeAccount();
                default ->{
                    System.out.println("Thanks for using our banking services.. Exited..!");
                    playAgain = false;
                }
            }
        }while (playAgain);
    }

    private void openBankAccount(){
        int choice = InputMethods.readIntInput("Account type (1-> Current/2-> Saving)", 1, 2);
        String holderName = InputMethods.readStringInput("Holder name");

        String accountType;
        if(choice == 1) accountType = "Current";
        else accountType = "Saving";

        double balance = 0;
        do {
            balance = InputMethods.readDoubleInput("Initial Deposit", 0, Double.MAX_VALUE);
            if(balance<0){
                System.out.println(red("Bank account not created, Exit is called... Exiting..."));
                return;
            }
            Map.Entry<Boolean, Double> result = bankObj.checkInitialDeposit(accountType, balance);
            if(!result.getKey() && result.getValue()>=0){
                //ask again for deposit
                System.out.println(red("Initial Deposit can not be less than " + result.getValue()));
            }else if(!result.getKey() && result.getValue()<0){
                System.out.println("Account Type is not correct");
            }else break;
        }while (true);
        String id = bankObj.createAccount(accountType, holderName, balance);
        if(id.isEmpty()){
            System.out.println("Bank account not created...!");
        }
        System.out.println("Bank Account is created with Account ID: " + id);
//        bank.checkAccountCreationEligibility(accountType, balance);
//        bank.openAccount("Current", holderName, balance, );
    }

    private void showAllAccount(){
        Map<String, Account> accountMap = bankObj.getAllAccounts();
        for (Account account : accountMap.values()){
            System.out.println(green(String.valueOf(account)));
        }
    }

    private void depositMoney(){
        //Deposit to account id
        //Depositing amount
        int choice = InputMethods.readIntInput("Account type (1-> Current/2-> Saving)", 1, 2);

        String accountType;
        if(choice == 1) accountType = "Current";
        else accountType = "Saving";

        String accountId = InputMethods.readStringInput("Account Id").toUpperCase();
        double balance = InputMethods.readDoubleInput("Deposit Amount", 0, Double.MAX_VALUE);
        if(balance<0){
            System.out.println(red("Deposit Failed, Exit is called... Exiting..."));
            return;
        }
        try {
            boolean moneyDeposited = bankObj.deposit(accountId, balance);
            if(!moneyDeposited) {
                System.out.println("Money not Deposited...!");
                return;
            }
            System.out.println(balance + " amount deposited to account...");
        }catch (AccountNotFoundException | AccountFrozenException e){
            System.out.println(red(e.getMessage()));
        }
    }

    private void withdrawMoney(){
        //Deposit to account id
        //Depositing amount
        int choice = InputMethods.readIntInput("Account type (1-> Current/2-> Saving)", 1, 2);
        String accountType;
        if(choice == 1) accountType = "Current";
        else accountType = "Saving";

        String accountId = InputMethods.readStringInput("Account Id").toUpperCase();
        double balance = InputMethods.readDoubleInput("Withdraw Amount", 0, Double.MAX_VALUE);
        if(balance<0){
            System.out.println(red("Withdrawal Failed, Exit is called... Exiting..."));
            return;
        }
        try {
            boolean moneyWithdrawed = bankObj.withdraw(accountType, accountId, balance);
            if (!moneyWithdrawed) {
                System.out.println("Money not Withdrawed...!");
                return;
            }
            System.out.println(balance + " amount withdrawal successful...");
        }catch (AccountNotFoundException | AccountFrozenException e){
            System.out.println(red(e.getMessage()));
        }
    }

    private void transferMoney(){
        //From account
        //to account
        // amount need to transfer
        String fromAccountId = InputMethods.readStringInput("From Account Id").toUpperCase();
        String toAccountId = InputMethods.readStringInput("To Account Id").toUpperCase();
        double balance = InputMethods.readDoubleInput("Transfer Amount", 0, Double.MAX_VALUE);
        try {
            bankObj.transfer(fromAccountId, toAccountId, balance);
        }catch (AccountNotFoundException | MoneyTransferFailedException | AccountFrozenException e){
            System.out.println(e.getMessage());
        }
    }

    private void miniStatement(){
        String accountId = InputMethods.readStringInput("Account Id").toUpperCase();
        try {
            List<Transaction> transactionHistory = bankObj.miniStatement(accountId);
            if(transactionHistory.isEmpty()){
                System.out.println("No transaction is made from this Account...!");
                return;
            }
            for (Transaction transaction : transactionHistory){
                System.out.println(transaction);
            }
        } catch (Exception e) {
            System.out.println(red(e.getMessage()));
        }
    }

    private void applyMonthlyInterest(){
        String accountId = InputMethods.readStringInput("Account id").toUpperCase();
        try {
            double monthlyInterest = bankObj.applyMonthlyInterest(accountId);
            System.out.println("Interest amount " + monthlyInterest + " added successfully..!");
        } catch (AccountNotFoundException e) {
            System.out.println(red(e.getMessage()));
        }
    }

    private void showAccountDetailsById(){
        String accountId = InputMethods.readStringInput("Account Id").toUpperCase();
        try {
            Account account = bankObj.accountDetails(accountId);
            System.out.println(account);
        } catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void freezeUnfreezeAccount(){
        String accountId = InputMethods.readStringInput("Account Id").toUpperCase();
        int choice = InputMethods.readIntInput("1 -> Freeze/2 -> Active", 1, 2);
        try {
            bankObj.freezeOrUnfreezeAccount(accountId, choice);
        }catch (AccountNotFoundException | FreezeUnfreezeAccountException e){
            System.out.println(red(e.getMessage()));
        }
    }
}
