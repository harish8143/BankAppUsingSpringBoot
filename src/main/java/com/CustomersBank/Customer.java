package com.CustomersBank;

import com.BankInter.Bank;

public class Customer implements Bank{

	private String name;
	private double balance;

	@Override
	public void AccounType() {
		// TODO Auto-generated method stub
		System.out.println("AccountType :"+"Savings");
	}

	@Override
	public void setName(String name) {
		// TODO Auto-generated method stub
		this.name=name;
	}

	@Override
	public void getName() {
		// TODO Auto-generated method stub
		System.out.println("Name :"+name);
	}

	@Override
	public void setBalance(double balance) {
		// TODO Auto-generated method stub
		this.balance=balance;
		
	}

	@Override
	public void getBalance() {
		// TODO Auto-generated method stub
		System.out.println("Balance :"+balance);
	}

}
