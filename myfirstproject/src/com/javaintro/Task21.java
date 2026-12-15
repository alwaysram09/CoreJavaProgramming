package com.javaintro;
//
public class Task21 {
  
	static {
    	ram();
    }
     
	//static method 1
	static void ram(){
		System.out.println("Static block 1 is executed");
		shiva();
	}
	
	//static method 2
    static void shiva(){
    	System.out.println("Static block 2 is executed");
    	Task21 t1=new Task21();
    t1.sankar();
    }
	
    void sankar(){
    	System.out.println("Instance block 1 is executed");
   vijay();
    	
    }
    
    void vijay(){
    	System.out.println("Instance block 2 is executed");
    
    }
     
    public static void main(String[] args) {
		 
		

	}

}
