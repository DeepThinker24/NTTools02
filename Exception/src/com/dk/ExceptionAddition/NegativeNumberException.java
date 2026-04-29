package com.dk.ExceptionAddition;

public class NegativeNumberException extends Exception{
	public NegativeNumberException() {
		super();
	}
	NegativeNumberException(String msg){
		super(msg);
	}
}
