package org.com.may12.May12Practice;

import java.util.Scanner;

public class Fibanccisequence {

	public static void main(String[] args) {

		
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of Fibonacci terms to display: ");
        int count = scanner.nextInt();

        
        int n1 = 0;
        int n2 = 1;
        int n3; 

        System.out.println("\nFibonacci Sequence up to " + count + " terms:");

        if (count <= 0) {
            System.out.println("Please enter a positive number of terms.");
        } else if (count == 1) {
            System.out.print(n1); 
        } else {
           
            System.out.print(n1 + ", " + n2); 

            
            for (int i = 2; i < count; ++i) {
                
                n3 = n1 + n2; 
                
                
                System.out.print(", " + n3);

                
                n1 = n2;            
                n2 = n3; 
            }
        }
        
        
        scanner.close();
		

	}

}
