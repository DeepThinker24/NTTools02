package com.dk.ATM;

public class SBIBankCard implements ATMCard{
	private double balance;
	public void deposit(double amt) throws NegativeAmountException{
		if(amt<=0)
			throw new NegativeAmountException("Don't pass  -ve number or zero");
		balance = balance+amt;
	}
	public void withdraw(double amt) throws NegativeAmountException, InsufficientFundException{
		if(amt<0)
			throw new NegativeAmountException("Don't pass  -ve number or zero");
		if(amt>balance)
			throw new InsufficientFundException("Insufficient Funds");
		balance = balance-amt;
	}
	
	@Override
	public void currentBalance() {
		// TODO Auto-generated method stub
		System.out.println(balance);
	}
}
