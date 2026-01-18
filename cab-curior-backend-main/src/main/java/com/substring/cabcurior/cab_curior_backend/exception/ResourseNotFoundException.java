package com.substring.cabcurior.cab_curior_backend.exception;

public class ResourseNotFoundException extends RuntimeException{

    public ResourseNotFoundException(String message){
        super(message);

    }
    public ResourseNotFoundException(){
        super(("Resourse not found!!"));
    }
}
