package com.dk.ATM;

public interface ATMCard {
	void deposit(double amt) throws NegativeAmountException;
	void withdraw(double amt) throws NegativeAmountException, InsufficientFundException;
	void currentBalance();
}
