package com.example.demomaven;

public class Atmwithdrawl {
	int balance;
	
	Atmwithdrawl(int balance){
		this.balance = balance;
	}
	
	void withdraw(int amount) {
		if(amount<0) {
			throw new ArithmeticException("Enter Only positive numbers");
		}
		if(amount>balance) {
			throw new ArithmeticException("Insufficent Balance");
		}
			
	 balance=balance-amount;
	 
	}

}
