package com.rays.autowiring.byType;

public class Payment {

	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public double pay(double amt) {
		
		if(amt > this.getBalance()) {
			throw new RuntimeException("balance is not availabe");
		}
		
		this.balance = this.balance - amt;
		
		return this.balance;
	}
}
