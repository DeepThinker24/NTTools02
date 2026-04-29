package com.dk.ATM;

public class NegativeAmountException extends Exception{
	public NegativeAmountException() {
		super();
	}
	public NegativeAmountException(String errMsg){
		super(errMsg);
	}
}
