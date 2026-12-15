package org.project.bank.bankexception;

public class AccountFrozenException extends BankException {
    public AccountFrozenException(String message) {
        super(message);
    }
}
