package org.com.may12.May12Practice;



    class reversestring {

	public static void main(String[] args) {
		
		String word = "veeraragavan";
		int length = word.length();
		
	    String rev= "";
	    
	    for (int i=length-1; i>=0; i--) {
			
	    	rev = rev + word.charAt(i);
			
		}
	    
	    System.out.println(rev);
	
	    
	    for(int i=0; i<5; i++) {
	    	System.out.println("*");
	    }
	
		

	}

}
