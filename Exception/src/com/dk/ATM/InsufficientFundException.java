package com.dk.ATM;

public class InsufficientFundException extends Exception{
	public InsufficientFundException() {
		super();
	}
	public InsufficientFundException(String errMsg) {
		super(errMsg);
	}
}
