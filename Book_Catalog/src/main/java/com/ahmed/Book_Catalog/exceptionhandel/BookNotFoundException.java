package com.ahmed.Book_Catalog.exceptionhandel;

public class BookNotFoundException extends RuntimeException{
	public BookNotFoundException(String message){
		super(message);
	}
}
