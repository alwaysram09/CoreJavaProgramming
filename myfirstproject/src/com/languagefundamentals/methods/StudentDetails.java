package com.languagefundamentals.methods;

import java.util.Scanner;
public class StudentDetails {

	//ii) No ReturnType and With Parameters
public static void main(String[] args) {
		System.out.println("Main Method Started..!!");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your First Name :");
		String fn = sc.nextLine();
		System.out.println("Enter your Last Name :");
		String ln = sc.nextLine();
		
		System.out.println("Enter your Age :");
		int age = sc.nextInt();
		
		System.out.println("Enter your Height :");
		float height = sc.nextFloat();
		System.out.println("Enter your Weight :");
		double weight = sc.nextDouble();
		
		System.out.println("Enter your Gender :");
		char gen = sc.next().charAt(0);
		
		StudentDetails sd=new StudentDetails();
		//Method Calling By Arguments
		sd.getFullName(fn,ln);
		sd.getAge(age);
		sd.heightAndWeightInfo(height,weight);
		sd.genderInfo(gen);
		System.out.println("Main Method Ended..!!");
	}

	void getFullName(String fname, String lname) {
		String fullname = fname + " " + lname;
		System.out.println("My Full Name is : " + fullname);
	}

	void getAge(int age) {
		System.out.println("My Age is : " + age);
	}

	void heightAndWeightInfo(float h, double w) {
		System.out.println("My Height is : " + h);
		System.out.println("My weight is : " + w);
	}

	void genderInfo(char g) {
		System.out.println("My Gender is : " + g);
	//	System.out.println("Gender Details are " +g);
	}

}