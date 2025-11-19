package com.spingboot.library_management_system.exception.AuthorExceptions;

import lombok.Getter;

@Getter
public class AuthorNotFoundException extends RuntimeException {
    private String message;

    public AuthorNotFoundException() {
        super("Author not found");
        this.message = "Author not found";
    }

    public AuthorNotFoundException(String message) {
        super(message);
        this.message = message;
    }
}
