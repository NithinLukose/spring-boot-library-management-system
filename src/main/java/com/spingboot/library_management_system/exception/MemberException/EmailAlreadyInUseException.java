package com.spingboot.library_management_system.exception.MemberException;

public class EmailAlreadyInUseException extends  RuntimeException{
    private String message;
    public EmailAlreadyInUseException(String message){
        super(message);
        this.message = message;
    }
}
