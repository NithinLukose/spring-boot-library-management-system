package com.spingboot.library_management_system.exception.MemberException;

public class MemberNotFoundException extends RuntimeException{
    String message;
    public MemberNotFoundException(String message) {
        super(message);
        this.message = message;
    }
    public MemberNotFoundException() {
        super("Member Not Found");
        this.message = "Member Not Found";
    }
}
