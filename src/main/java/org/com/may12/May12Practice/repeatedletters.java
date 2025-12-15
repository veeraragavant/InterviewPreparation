package org.com.may12.May12Practice;



public class repeatedletters {

	public static void main(String[] args) {
		
		String a = "abab";
		
		int length = a.length();
		
		System.out.println(length);
		
		///               3
		for(int i=0; i<=length; i++) {
			
			for(int j= i+1; j<=length-1; j++) {      
				
				if (a.charAt(i)==a.charAt(j)) {
								
					System.out.println(a.charAt(i));
				}
				
			}
		}

	}
}


