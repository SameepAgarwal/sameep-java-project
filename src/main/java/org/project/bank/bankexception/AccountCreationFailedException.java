package org.project.bank.bankexception;

public class AccountCreationFailedException extends BankException {
    public AccountCreationFailedException(String message) {
        super(message);
    }
}
