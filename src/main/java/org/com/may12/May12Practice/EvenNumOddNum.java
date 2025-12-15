package org.com.may12.May12Practice;

public class EvenNumOddNum {

	public static void evennum() {
		
		int num = 20;	
		
			if (num%2==0) {
				System.out.println(num + " :is the Even Number");
				
			}
			else {
				System.out.println(num + " :is Not the Even Number");
			}
		}
	
	
	public static void oddnum() {
		
		int num=8;
		
		if (num%2!=0) {
			System.out.println(num + " :is the Odd Number");
		}
		else {
			System.out.println(num + " :is Not the Odd Number");
		}
		
		
	}
		
	
	
	public static void main(String[] args) {
		EvenNumOddNum en = new EvenNumOddNum();
		//en.evennum();
		en.oddnum();
	}
	
}
