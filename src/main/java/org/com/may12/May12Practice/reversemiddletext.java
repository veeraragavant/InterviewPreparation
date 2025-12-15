package org.com.may12.May12Practice;

public class reversemiddletext {

	
	public static void main (String[]args) {
		
		
		
	        String str = "goodmorningbuddy";
	        String target = "morning";
	        String rev = "";

	        
	        int startIndex = str.indexOf(target);

	        
	        for(int i=target.length()-1; i>=0; i--) {
	        	
	        	rev = rev + target.charAt(i);
	        	
	        }
	        
	           
	           System.out.println(rev);

	            
	            String result = str.substring(0, startIndex) 
	                          + rev
	                          + str.substring(startIndex + target.length());

	            System.out.println("Original: " + str);
	            System.out.println("Modified: " + result);
	            

	            
	        
	    }
	}
	
	

