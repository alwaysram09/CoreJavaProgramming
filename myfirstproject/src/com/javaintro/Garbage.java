package com.javaintro;

public class Garbage {
	//@override
	protected void finalize() throws Throwable{
		System.out.println("Hello Mama");
	}
	
	void ram() {
		System.out.println("Mathu Vadalara");
	}
	
	public static void main(String[] args) {
		//creating the 3 objects like below
		Garbage g1=new Garbage(); //@2b2fa4f7
		Garbage g2=new Garbage(); //@1dbd16a6
		Garbage g3=new Garbage(); //@7ad041f3

		
		System.out.println(g1);
		System.out.println(g2);
		System.out.println(g3);
		
		//1.Nullifying
		g1=null;
		//System.out.println(g1);
		
		//2.re assigning
		g2=g3;
		//System.gc();
		System.out.println(g2);
        System.out.println(g3);
		
		//3.Anonymous
		new Garbage().ram();
		System.gc();
		
		
		
	}
	  //4.Method Inside or out of scope
	static {
		System.out.println("Game Started");
		Garbage g4=new Garbage();
		System.out.println("Game ended");
		System.gc();
	}
}
	
