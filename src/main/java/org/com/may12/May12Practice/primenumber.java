package org.com.may12.May12Practice;

public class primenumber {

	public static void main(String[] args) {
		
		int num = 19;
		
		boolean result = false;
		
		if (num==0 || num==1) {
			result = true;
		}
		
		for(int i=2; i<=num/2; i++) {
			if (num%i==0) {
				result=true;
				break;
			}
		}
		
		if (!result) {
			System.out.println("It is a Prime Number");
		}
		
		else {
			System.out.println("It is Not a Prime Number");
		}
		
	}
	
	
}
