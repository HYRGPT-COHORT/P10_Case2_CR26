package com.deloitte.exception;

public class AppException extends RuntimeException {
    
    private int statusCode;
    
    // Constructor with message only (defaults to 400)
    public AppException(String message) {
        super(message);
        this.statusCode = 400;
    }
    
    // Constructor with message and status code
    public AppException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }
    
    public int getStatusCode() {
        return statusCode;
    }
}


