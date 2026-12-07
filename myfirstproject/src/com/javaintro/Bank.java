package com.javaintro;

public class Bank {
	String AccountNumber;
	String HolderName;
	double MobileNumber;
	double Balance;
	String Branch;
	
	void details(String accNo,String name,double mobile,double bal,String br) {
		AccountNumber=accNo;
		HolderName=name;
		MobileNumber=mobile;
		Balance=bal;
		Branch=br;
	}
	 void display() {
		 System.out.println("Customer Detsils:" +
				 "\n Account Number is: "+AccountNumber+
				 "\n Holder Name is: "+HolderName+
				 "\n Mobile Number is: "+MobileNumber+
				 "\n Balance is :"+Balance+
				 "\n Branch is: "+Branch);
		 System.out.println("********************************");
	 }

	public static void main(String[] args) {
		Bank b1=new Bank();
		Bank b2=new Bank();
		Bank b3=new Bank();
		Bank b4=new Bank();
		
		b1.details("4586102759","Ram",7288825723L,50000,"Choutuppal");
		b2.details("9871236544","Sahiba",6303399898L,80000,"HayathNagar");
		b3.details("6804597213","Rohith",7095265723L,84000,"JublieHills");
		b4.details("9701158462","Manasa",8264975120L,75000,"Mancherial");
		
		b1.display();
		b2.display();
		b3.display();
		b4.display();
		

	}

}
