package com.deloitte.exception;

public class AppException extends RuntimeException {
    
    private int statusCode;
    
  
    /**
     * Constructor with message only (defaults to 400)
     * @param message
     */
    public AppException(String message) {
        super(message);
        this.statusCode = 400;
    }
    
    
    /**
     * Constructor with message and status code
     * @param message
     * @param statusCode
     */
    public AppException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }
    
    /**
     * 
     * @return
     */
    public int getStatusCode() {
        return statusCode;
    }
}


