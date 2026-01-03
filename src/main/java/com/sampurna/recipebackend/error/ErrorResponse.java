package com.sampurna.recipebackend.error;

public class ErrorResponse {

    String message;
    String path;
    int status;

    //constructor
    public ErrorResponse(){

    }

    //parameterized constructor
    public ErrorResponse(String message, String path, int status) {
        this.message = message;
        this.path = path;
        this.status = status;
    }

    //getter
    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }

    public int getStatus() {
        return status;
    }
}
