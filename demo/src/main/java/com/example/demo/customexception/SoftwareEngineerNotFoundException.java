package com.example.demo.customexception;

public class SoftwareEngineerNotFoundException extends RuntimeException {

    public SoftwareEngineerNotFoundException(String message){
        super(message);
    }
}
