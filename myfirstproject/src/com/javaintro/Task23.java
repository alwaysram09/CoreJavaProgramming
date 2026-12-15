package com.javaintro;

public class Task23 {
	//static Task23 t = new Task23();

	//Static
	static void ram(){
		System.out.println("Static block 1 is executed");
		shiva();
	}
	//static
    static void shiva(){
    	System.out.println("Static block 2 is executed");
    }
	
    void sankar(){
    	System.out.println("Instance block 1 is executed");
    
    }
    
    void vijay(){
    	System.out.println("Instance block 2 is executed");
    }
     
	public static void main(String[] args) {
		ram();
		Task23 t = new Task23();
		t.sankar();
		t.vijay();


	}

}

