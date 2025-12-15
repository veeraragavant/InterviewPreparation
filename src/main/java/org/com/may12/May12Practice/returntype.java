package org.com.may12.May12Practice;

public class returntype {

	
	public static int findarea(int length , int width) {
		
		int area = length * width;
		
		return area;
		
		
	}
	
	
	public static void main(String[] args) {
		
		int totallength = 25;
		int totalwidth = 30;
		
		int totalarea = findarea(totallength, totalwidth);
		
		System.out.println("The Total Calculated ARea Is: " + totalarea);
		
	}
	
	
}
