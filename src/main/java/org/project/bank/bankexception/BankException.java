package org.project.bank.bankexception;

public class BankException extends Exception {
    public BankException(String message) {
        super(message);
    }

    public BankException(String message, Throwable cause){
        super(message, cause);     // for wrapping another exception
    }
}
