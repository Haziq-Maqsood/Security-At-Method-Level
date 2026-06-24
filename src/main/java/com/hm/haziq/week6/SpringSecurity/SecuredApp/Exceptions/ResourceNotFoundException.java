package com.hm.haziq.week6.SpringSecurity.SecuredApp.Exceptions;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
