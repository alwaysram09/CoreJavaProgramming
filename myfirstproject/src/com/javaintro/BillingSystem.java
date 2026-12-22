package com.javaintro;

/*
1. Write a Java program named BillingSystem that simulates a retail checkout process

1. Declare :
* byte itemCount
* double itemPrice
* int discount
* char grade
1. Widening Casting: Store discount (int) into a double variable exactDiscount.
2. Calculate finalBill after applying the discount (subtotal - (subtotal * exactDiscount / 100)).
3. Narrowing Casting: Convert finalBill (double) into an int variable roundedBill.
4. Convert grade (char) into its ASCII int value gradeCode.
5. Print finalBill, roundedBill, and gradeCode*/

public class BillingSystem {

	//1.Declare Variables
	byte itemCount;
	double itemPrice;
	int discount;
	char grade;
	
	public static void main(String[] args) {
		BillingSystem b1 = new BillingSystem();
		b1.itemCount=9;
		b1.itemPrice=5000.99;
		b1.discount=50;
		b1.grade='A';
		
		//2.Widening Casting(Implicit)
		double exactDiscount=b1.discount;

		//3.Calculate Subtotal
		double subtotal=b1.itemCount*b1.itemPrice;
		
		//4.Calculate FinalBill
		double finalBill=(subtotal-(subtotal*exactDiscount/100));
		
		//4.Narrowing Casting(Explicit) double finalbill into int roundedbill
		int roundedBill=(int) finalBill;
		
		//5.Convert Character into ASCII value
		int gradeCode=(int) b1.grade;
		
		//Print Details
		System.out.println("Item Count is: "+b1.itemCount);
		System.out.println("Item Price is: "+b1.itemPrice);
		System.out.println("Discount is: "+b1.discount);
		System.out.println("Grade is: "+b1.grade+"\n");
		System.out.println("SubTotal is: "+subtotal);
		System.out.println("Exact Discount is: "+exactDiscount);
		System.out.println("FinalBill is: "+finalBill);
		System.out.println("RoundedBill is: "+roundedBill);
		System.out.println("Grade Code is: "+gradeCode);
			

	}

}
