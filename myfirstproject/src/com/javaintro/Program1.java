package com.javaintro;
//calling static & instance methods in main method only
public class Program1 {
	
	//Static Method 1
	public static void method1(){
		System.out.println("Static method 1 calling");
	}
	
	//Static Method 2
	public static void method2(){
		System.out.println("Static method 2 calling");
	}
	
	//Instance Method 1
	void instance1(){
		System.out.println("Instance method 1 calling");
	}
	
	//Instance Method 2
	void instance2(){
		System.out.println("Instance method 2 calling");
	}
	
	public static void main(String[] args) {
		Program1 p=new Program1();
		method1();
		method2();
		p.instance1();
		p.instance2();

	}

}
