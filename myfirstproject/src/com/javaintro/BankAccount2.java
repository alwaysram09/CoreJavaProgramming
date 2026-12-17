package com.javaintro;

public class BankAccount2 {
static int count=1334;
{
count++;	
}
	long accNo =1334;
	String name="Ram";
	long mobile=7288825723L;
	String ifscCode="ICICB00C12";
	long bal=45000;
	
	//long accountno=7095265723L;
	String holdername="Shiva";
	long mobileno=9944558821L;
	String ifsc="PNB08DF629";
	long balance=98000;
	
	
public static void main(String[] args) {
	BankAccount2 b=new BankAccount2();
	System.out.println("\n" +b.accNo+ "\n" +b.name+ "\n" +b.mobile+ "\n" +b.ifscCode+ "\n" +b.bal);
//	System.out.println(b.name);
//	System.out.println(b.mobile);
//	System.out.println(b.ifscCode);
//	System.out.println(b.bal);
	System.out.println("**************************");
	System.out.println("\n"+b.count+ "\n" +b.holdername+ "\n" +b.mobileno+"\n"+b.ifsc+"\n"+b.balance);
//	System.out.println(b.holdername);
//	System.out.println(b.mobileno);
//	System.out.println(b.ifsc);
//	System.out.println(b.balance);
}
}