package com.javaintro;

///Whenever the data is same for all the objects then go and use static variables
///Whenever the data is changing from object to object then go and use instance variables
/// 
/// Static data related information can store it into Method Area
/// Instance data related information can store it into Heap Area
/// 
/// Static data loads whenever class load to the memory
/// Instance data loads whenever we create object
public class Cricketer {

//	Cricketer(){
//		System.out.println("I am the Constructor");
//	}

	///Declaration of Static Variables --> Method Area
	static String countryName;
	static int countryId;

	///Declaration of Instance Variables --> Heap Area
	String cricketerName;
	int jersyNumber;

	public static void main(String[] args) {
		System.out.println("Main Method Started !!");
		System.out.println("Welcome to Indian Cricket Team Info ");

		///Initialization of static variables
		countryName = "India";
		countryId = 91;

		/// Accessing the Static data directly in the main method because main method
		/// is static
		System.out.println("Country Name : " + countryName);
		System.out.println("Country ID : " + countryId);

		/// How can we access instance data in static area ..? 
		/// ANS: Create a Object

		/// LHS : Cricketer --> Class Name & msd --> Reference Variable RHs : new is a
		/// keyword to create object Cricketer(); --> Constructor calling Whenever the
		/// program does not contain any constructors then Java Compiler
		///   creates default constructor which we cannot see.

//		System.out.println("************Object-1 Info*************");
		Cricketer msd = new Cricketer();// Object Creation
		
		msd.cricketerName = "Mahendra Singh Dhoni";
		msd.jersyNumber = 7;
		///Accessing the instance data by using Object Reference variable
		System.out.println("Cricketer Name : " + msd.cricketerName);
		System.out.println("Jersy Number : " + msd.jersyNumber);
		
		System.out.println("\n************Object-2 Info*************");
		/// For every Object a new instance copy will create with default values.
		Cricketer virat = new Cricketer();
		
		virat.cricketerName = "Virat Kohli";
		virat.jersyNumber = 18;
		
		System.out.println("Country Name : " + countryName);
		System.out.println("Country ID : " +countryId);
		System.out.println("Cricketer Name : " + virat.cricketerName);
		System.out.println("Jersy Number : " + virat.jersyNumber);
		
		System.out.println("\n************Object-3 Info*************");
		Cricketer rohit = new Cricketer();
		
		rohit.cricketerName = "Rohith Sharma";
		rohit.jersyNumber = 45;
		
		System.out.println("Country Name : " + countryName);
		System.out.println("Country ID : " +countryId);
		System.out.println("Cricketer Name : " + rohit.cricketerName);
		System.out.println("Jersy Number : " + rohit.jersyNumber);
		
		System.out.println("\n************Object-4 Info*************");
		Cricketer kl = new Cricketer();
		
		kl.cricketerName = "K Lokesh Rahul";
		kl.jersyNumber = 1;
		
		System.out.println("Country Name : " + countryName);
		System.out.println("Country ID : " +countryId);
		System.out.println("Cricketer Name : " + kl.cricketerName);
		System.out.println("Jersy Number : " + kl.jersyNumber);
		
		System.out.println("\n************Object-5 Info*************");
		Cricketer vs = new Cricketer();
		
		countryName = "Bharath";
		countryId = 92;
		vs.cricketerName = "Vaibhav SooryaVamshi";
		vs.jersyNumber = 3;
		
		System.out.println("Country Name : " + countryName);
		System.out.println("Country ID : " +countryId);
		System.out.println("Cricketer Name : " + vs.cricketerName);
		System.out.println("Jersy Number : " + vs.jersyNumber);
		
		/// Access the Instance Data is not possible in static area directly. CE :
		/// Cannot make a static reference to the non-static field cricketerName
//		System.out.println("Cricketer Name : " + cricketerName);
		/// CE : Cannot make a static reference to the non-static field jersyNumber
//		System.out.println("Jersy Number : " + jersyNumber);
		
		
		System.out.println("\n************Object-6 Info*************");
		Cricketer sri = new Cricketer();
		sri.countryId = +1;
		sri.countryName = "USA";
		sri.jersyNumber = 9;
		sri.cricketerName = "Srikanth";
		System.out.println("Country Name : " + countryName);
		System.out.println("Country ID : " +countryId);
		System.out.println("Cricketer Name : " + sri.cricketerName);
		System.out.println("Jersy Number : " + sri.jersyNumber);
		
		System.out.println("Main Method Ended !!");
	}

}










