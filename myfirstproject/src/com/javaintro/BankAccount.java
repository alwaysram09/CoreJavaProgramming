package com.javaintro;

public class BankAccount {

	static long accNo;
	String name;
	long mobile;
	String ifsc;
	int bal;
	
	void details() {
		BankAccount b1=new BankAccount();
		b1.accNo=1334;
		b1.name="Sahiba";
		b1.mobile=7288825723L;
		b1.ifsc="SBIHYTC143";
		b1.bal=50000;
		b1.display();
		
		BankAccount b2=new BankAccount();
		b2.accNo=accNo+1;
		b2.name="Preethi";
		b2.mobile=6303399898L;
		b2.ifsc="PNB000C127";
		b2.bal=60000;
		
		//Instance Method Calling
		//b1.display();
		System.out.println("*******************");
		b2.display();
		
	}
	void display() {
		System.out.println("Account Number is: "+accNo);
		System.out.println("Holder Name is: "+name);
		System.out.println("Mobile Number is: "+mobile);
		System.out.println("IFSC Code is: "+ifsc);
		System.out.println("Balance is: "+bal);
	}
	
	public static void main(String[] args) {
		BankAccount d=new BankAccount();
		d.details();
	}

}
