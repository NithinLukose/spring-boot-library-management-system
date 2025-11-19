package com.spingboot.library_management_system.exception.LoanException;

public class LoanNotFoundException extends RuntimeException {
    String message;
    public LoanNotFoundException(String message) {
        super(message);
        this.message = message;
    }
}
