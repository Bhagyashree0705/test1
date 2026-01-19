package test1;

import java.util.Scanner;

public class ifelse {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		System.out.println("Enter the number: ");
//		Scanner sc= new Scanner(System.in);
//		int a= sc.nextInt();
//		
//		if(a%3==0)
//			System.out.print("fun ");
//		if(a%7==0)
//			System.out.println("buzz");
		
		System.out.println("Enter the number: ");
		Scanner sc= new Scanner(System.in);
		int a= sc.nextInt();
		if(a%3==0 && a%7==0)
			System.out.println("fun buzz");
		else if(a%3==0)
			System.out.println("fun");
		else
			System.out.println("buzz");
			
		
		
	

	}

}
