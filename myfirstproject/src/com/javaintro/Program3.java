package com.javaintro;

//creating 2 static methods,2 instance methods and calling only one method in main method
public class Program3 {

	//static method1
	static void vijay()
	{
		System.out.println("Static method 1 is calling");
		ram();
	}
	
	//static method2
	static void ram()
	{
	System.out.println("Static method 2 is calling");
	Program3 p=new Program3();
	p.shiva();
	}
	
	//instance method1
	void shiva()
	{
		System.out.println("Instance method 1 is calling");
		/* we can call a instance method in another instance method
		 * without creating the object
		 * so no need to create an object for another instance variable */
		rohith();
	}
	
	//Instance method2
	void rohith()
	{
		System.out.println("Instance method 2 is calling");
	}
	public static void main(String[] args) {
		vijay();
	}

}
