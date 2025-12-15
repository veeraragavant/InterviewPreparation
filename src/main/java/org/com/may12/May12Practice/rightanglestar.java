package org.com.may12.May12Practice;

public class rightanglestar {

	

		
		public static void right() {
			
			for(int i=1; i<=5; i++) {
				for(int j=1; j<=i; j++) {
					System.out.print("*");
				}
				System.out.println();
			}
			
		}
		
		
		public static void left() {
			
			for(int i =1; i<=5; i++ ) {
				for(int j=5; j>=i; j--) {
					System.out.print("*");
				}
				
				System.out.println();
			}
			
		}

			
		
		public static void main(String[] args) {
			
			rightanglestar ras = new  rightanglestar();
			ras.left();
			
			
	}

}
