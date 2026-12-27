package com.languagefundamentals.methods;

/*Write a Java Program take 4 methods with two arguments and every method 
do different arithmetic calculation , Each method Result should be passed 
into first argument to its next method continue the process for all methods*/

import java.util.Scanner;

//With ReturnType With Parameters
public class ArithmeticMethods {

	static Scanner sc = new Scanner(System.in);
	int a;
	int b;
	int c;
	int d;
	int e;
	int sum;
	int sub;
	int mul;
	double div;

	public static void main(String[] args) {
		ArithmeticMethods wp = new ArithmeticMethods();
		
		System.out.println("Enter the 1st Number ");
		wp.a = sc.nextInt();
		System.out.println("Enter the 2nd Number ");
		wp.b = sc.nextInt();
		
		//Addition
		wp.sum=wp.addition(wp.a, wp.b);
		System.out.println("Addition is : " +wp.sum+"\n ");
		
		//Subtraction
		System.out.println("Enter the value for Subtraction ");
		wp.c= sc.nextInt();
		wp.sub=wp.sum-wp.c;
		wp.subtraction(wp.sum,wp.c);
		System.out.println("Subtraction is : "+wp.sub+ "\n");
		
		//Multiplication
		System.out.println("Enter the value for Multiplication ");
		wp.d=sc.nextInt();
		wp.mul=wp.sub*wp.d;
		System.out.println("Multiplication is : " +wp.mul+ "\n");
		
		//Division
		System.out.println("Enter the value for Division ");
		wp.e=sc.nextInt();
		wp.div=wp.mul/wp.e;
		System.out.println("Multiplication is : " +wp.div+ "\n");
		
	}

	int addition(int a, int b) {
		return a+b;
	}
	
	int subtraction(int sum,int c) {
		return sum-c;
	}
	
	int multiply(int sub,int d) {
		return sub*d;
	}
	
	int division(int mul, int e) {
		return mul*e;
	}
}
