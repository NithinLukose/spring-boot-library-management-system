package com.spingboot.library_management_system.exception.BookExceptions;

import lombok.Getter;

@Getter
public class BookNotFoundException extends  RuntimeException {
    String message;
    public BookNotFoundException() {
        super("Book not found");
        this.message = "Book not found";
    }
    public BookNotFoundException(String message) {
        super(message);
        this.message = message;
    }
}
