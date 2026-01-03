package com.sampurna.recipebackend.exception;

public class ServiceDownException extends RuntimeException {

    public ServiceDownException(String message){
        //To correctly pass the message to the parent RuntimeException class, you must include the super(message). Without it, the error message will be lost when the exception is thrown.
        super(message);
    }
}
