package com.safra.sarasin.equiz.exceptions;

public class ApiException extends RuntimeException {

    public ApiException(){
    }

    public ApiException(String messageErr) {
        super(messageErr);
    }

}
