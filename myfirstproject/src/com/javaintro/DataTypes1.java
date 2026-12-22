package com.javaintro;
//Wrapper Object Data Types to Primitive Data Types
public class DataTypes1 {

	Byte b = 9;
	byte b1;

	Short s = 115;
	short s1;

	Integer i = 126;
	int i1;

	Long l=99874551354656L;
	long l1;
	
	Float f = 985.485F;
	float f1;

	Double d = 12548.546;
	double d1;

	
//	Byte b = 9;
//	byte b1=b;
//
//	Short s = 115;
//	short s1=s;
//
//	Integer i = 126;
//	int i1=i;
//
//	Long l=99874551354656L;
//	long l1=l;
//	
//	Float f = 985.485F;
//	float f1=f;
//
//	Double d = 12548.546;
//	double d1=d;
	
	public static void main(String[] args) {
		DataTypes1 d = new DataTypes1();
		System.out.println("Welcome to Data Types in Java By Srikanth Sir...!!! \n");
		System.out.println("Byte Value is: " + d.b);
		System.out.println("byte value is: " + (d.b1 = d.b) + "\n");

		System.out.println("Short Value is: " + d.s);
		System.out.println("short value is: " + (d.s1 = d.s) + "\n");

		System.out.println("Integer Value is: " + d.i);
		System.out.println("int value is:" + (d.i1 = d.i) + "\n");

		System.out.println("Long Value is: " + d.l);
		System.out.println("long value is:" + (d.l1 = d.l) + "\n");
		
		System.out.println("Float Value is: " + d.f);
		System.out.println("float value is: " + (d.f1 = d.f) + "\n");

		System.out.println("Double Value is: " + d.d);
		System.out.println("double value is: " + (d.d1 = d.d));
		
//		System.out.println(d.b);
//		System.out.println(d.b1);
//		
//		System.out.println(d.s);
//		System.out.println(d.s1);
//		
//		System.out.println(d.i);
//		System.out.println(d.i1);
//		
//		System.out.println(d.l);
//		System.out.println(d.l1);
//		
//		System.out.println(d.f);
//		System.out.println(d.f1);
//		
//		System.out.println(d.d);
//		System.out.println(d.d1);

	}

}
