package org.com.may12.May12Practice;

import java.util.Scanner;

public class Whitespace {

	public void onewhite() {
		
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Please Enter any Text");
		
		String next = sc.nextLine();
		
		System.out.println("Entered Text is :" +next);
		
		//String next = "Hii There Its Veera";
		
		String replace = next.replace(" ", "");
		
		System.out.println(replace);
		
		StringBuilder sb = new StringBuilder("  llo");
		StringBuilder replace2 = sb.replace(0, 2, "");
		
		
		System.out.println(replace2);

	}
	
	
	public void allwhite() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Word to Remove White Spaces");
		
		String nextLine = sc.nextLine();
		
		String replaceAll = nextLine.replaceAll("\\s+", "");
		
		System.out.println("After Removed Whitespaces: "+replaceAll);
		
		
	}
	
	
	
	public static void main(String[] args) {
		
		Whitespace ws = new Whitespace();
		
		ws.allwhite();
		
	}
	
	

}
