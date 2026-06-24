package com.hm.haziq.week6.SpringSecurity.SecuredApp.Exceptions;
public class ResourceNotCreatedException extends RuntimeException{
    public ResourceNotCreatedException(String message) {
        super(message);
    }
}
