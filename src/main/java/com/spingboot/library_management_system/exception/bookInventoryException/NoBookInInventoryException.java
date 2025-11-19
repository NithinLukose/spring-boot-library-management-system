package com.spingboot.library_management_system.exception.bookInventoryException;

public class NoBookInInventoryException extends RuntimeException{
    String message;
    public NoBookInInventoryException() {
        super("Book not found");
        this.message = "Book not found";
    }
    public NoBookInInventoryException(String message) {
        super(message);
        this.message = message;
    }
}
