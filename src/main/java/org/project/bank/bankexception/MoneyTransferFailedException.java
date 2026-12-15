package org.project.bank.bankexception;

public class MoneyTransferFailedException extends BankException {
    public MoneyTransferFailedException(String message) {
        super(message);
    }
}
