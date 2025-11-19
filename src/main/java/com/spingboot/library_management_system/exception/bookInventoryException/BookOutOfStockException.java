package com.spingboot.library_management_system.exception.bookInventoryException;

public class BookOutOfStockException extends RuntimeException{
    String message;
    public BookOutOfStockException(String message) {
        super(message);
        this.message = message;
    }
    public BookOutOfStockException(){
        super("Book Out Of Stock");
        this.message = "Book Out Of Stock";
    }
}
