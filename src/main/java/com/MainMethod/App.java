package com.MainMethod;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.BankInter.Bank;

public class App {
	public static void main (String[]args) {
		ApplicationContext context= new ClassPathXmlApplicationContext("Beans.xml");
		Bank b=(Bank) context.getBean("Customer");
		b.AccounType();
		b.setName("Harish");
		b.getName();
		System.out.println(b);
	}

}
