package org.com.may12.May12Practice;

public class repeatednum {

	public static void main(String[] args) {
		
		int [] a = {1,2,3,1,2};
		
		int length = a.length;
		
		System.out.println(length);
		
		for(int i=0; i<=length; i++) {
			
			for(int j=i+1; j<=length-1; j++) {
				
				if(a[i]==a[j]) {
					
					System.out.println(a[i]);
					
				}
				
			}
		}
		
	}

}
