package org.com.may12.May12Practice;

import java.util.Iterator;

public class palindrome {

	public static void main(String[] args) {


		String word = "suus";
		String revword= "";
		int length = word.length();
		System.out.println(length);
		
		for (int i=length-1; i>=0; i--) {
			
			revword = revword + word.charAt(i);
		}

		if (word.equals(revword)) {
			System.out.println("The Given String is a PALINDROME");
		}
		
		else {
			System.out.println("The Given String is a NOT A PALINDROME");
		}
		
	}

}
