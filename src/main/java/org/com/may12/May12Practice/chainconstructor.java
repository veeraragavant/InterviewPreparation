package org.com.may12.May12Practice;

public class chainconstructor {

	public chainconstructor() {
		
		this(1);
		
		
		System.out.println("1st Method");		
	}
	
	
	
	public chainconstructor(int a) {
	
		this("Name");
		
		System.out.println("2nd Method" + a);
}
	
	
	
	public chainconstructor(String b) {
		
		
		
		System.out.println("3rd Method" + b);
	}
	
	
	public static void main(String[] args) {
		
		chainconstructor aa = new chainconstructor();
	
		
	}
	
	
	
	
	
	
}
