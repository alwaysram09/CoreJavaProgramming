package com.javaintro;

//write a Java program to find the count of object created in given class 


public class Task1 {
static int x;

	public static void main(String[] args) {
		Task1 a =new Task1();
		Task1 b =new Task1();
		Task1 c =new Task1();
		Task1 d =new Task1();
		System.out.println(x);
	}
	{
		x++;
	}
}
