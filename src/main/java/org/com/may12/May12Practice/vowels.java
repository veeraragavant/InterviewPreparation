package org.com.may12.May12Practice;



public class vowels {

	public static void main(String[] args) {


		String name = "Aero";
		
		String name1 = name.toLowerCase();
		
		for (int i = 0; i<name1.length(); i++) {
			
			char charAt = name1.charAt(i);
			
			if (charAt=='a' || charAt=='e' || charAt=='i' || charAt=='o' || charAt=='u') {
				
				System.out.println(charAt);
				
			}
			
		}
		

	}

}
