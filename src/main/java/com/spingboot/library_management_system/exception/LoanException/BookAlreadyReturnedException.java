package com.spingboot.library_management_system.exception.LoanException;

public class BookAlreadyReturnedException extends RuntimeException {
    String message;
    public BookAlreadyReturnedException(String message) {
        super(message);
        this.message = message;
    }
}
