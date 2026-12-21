package com.javaintro;
//do no calling static & instance methods in main method
public class Program2 {

	//Static method1
	 static void method1() {
		System.out.println("Static method 1 is calling");
	}
	
	//Static method2
	 static void method2() {
		System.out.println("Static method 2 is calling");
	}
	 
	 void instance1() {
		 System.out.println("Instance method 1 is calling");
	 }

	 void instance2() {
		 System.out.println("Instance method 2 is calling");
	 }
	public static void main(String[] args) {
	}
 
	static {
		Program2 p=new Program2();
		method1();
		method2();
		//Program2 p=new Program2();
		p.instance1();
		p.instance2();
	}
}
