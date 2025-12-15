package org.com.may12.May12Practice;

import java.util.Iterator;

public class reverse_letters_notword {

	
	
	public static void main(String[] args)  {
		
   
		String word = "Java Selenium";
		
		String revword = "";
		String revword1= "";
		
		
		String[] split = word.split(" ");
		
		String text0 = split[0];
		String text1 = split[1];
		
		System.out.println(text0 + text1);
		
		for (int i=text0.length()-1; i>=0; i-- ){			
			revword= revword+text0.charAt(i);
		}
		
		for (int i=text1.length()-1; i>=0; i--) {
			revword1 = revword1+text1.charAt(i);		
		}
		
		System.out.println("The Revised Letters of 1st Word is :" + revword);
		System.out.println("The Revised Letters of 1st Word is :" + revword1);
		
		String Finalresult= revword+" "+revword1;
		
		System.out.println(Finalresult);
		
	}
	
}
