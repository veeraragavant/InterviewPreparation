package org.com.may12.May12Practice;

public class TwoDimensionalArray {

	
	public static void inttwod() {
		
		
		int[][] twod = new int [2][2];
		
		twod[0][0] = 1;
		twod[0][1] = 2;
		twod[1][0] = 3;
		twod[1][1] = 4;
		
		System.out.println(twod.length);
		System.out.println("2nd Row 2nd Column Value is: " + twod[1][1]);
		
	}
	
	
	public void stringtwod() {
		
		
		String [][]  strtwod = new String [2][2];
		
		strtwod[0][0] = "One";
		strtwod[0][1] = "Two";
		strtwod[1][0] = "Three";
		strtwod[1][1] = "Four";
		
		System.out.println(strtwod.length);
		System.out.println("2nd Row 2nd Column Value is: " + strtwod[1][1]);
		
	}
	
	
	// DECLARATION AND INITIALIZATION DIRECTLY WITHOUT CREATING SIZE
	
	public static void anotherintmatrix() {
		
		int [][] nestedx = {
				{1,2},
				{3,4},
				
	};
		
		System.out.println("2nd Row 2nd Column Value is: " + nestedx[1][1]);
		
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		
		TwoDimensionalArray eng = new TwoDimensionalArray();
		eng.inttwod();
		eng.stringtwod();
		eng.anotherintmatrix();
		
	}
	

	

	
	
	
	
	
}
