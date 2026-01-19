package test1;

import java.util.Scanner;

public class palindrome {
	
	public static void pd(int num) {
		
		int num2,a,rev;
		rev=0;
		
		while(num!=0) {
			a=num%2;
			rev=rev*10+a;
			num=num/2;
			
		}
		
		if(num==rev)
			System.out.println("palindrome");
		else
			System.out.println("not palindrome");
			
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int a=sc.nextInt();
		pd(a);
		

	}

}
