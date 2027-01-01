package com.training.library_api.exception;

public class DuplicateIsbnException extends RuntimeException{
    public DuplicateIsbnException(String isbn)
    {
        super("The Book with ISBN" +isbn+ "Already Exist");
    }
}
