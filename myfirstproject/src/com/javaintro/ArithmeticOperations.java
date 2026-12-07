package com.javaintro;

//import java.util.Scanner;

/*Create a Java program for calculating the 2 values by different operations
on different methods. Take 2 variables(a,b) on class level calculat on methods.*/

public class ArithmeticOperations {
	
	int a=9;
	int b=3;
	//Scanner scanner = new Scanner(System.in);
	
	// int a =scanner.nextInt();
    // int b =scanner.nextInt();
	void add() {
		int result=a+b;
		System.out.println("Addition is: "+result);
	}
	
	void sub() {
		int result=a-b;
		System.out.println("Subtraction is: "+result);
	}
	

	public static void main(String[] args) {
		ArithmeticOperations s=new ArithmeticOperations();
		s.add();
		s.sub();

	}

}
