package test1;

import java.util.Scanner;

public class fibonacci {
	
	public static void fibo(int num2) {
		
		int a,b,c;
		a=0;
		b=1;
		System.out.print(a+" "+b);
		
		
		if(num2>2)
			for(int i=0; i<num2-2;i++) {
				c=a+b;
			    System.out.print(" "+ c);
			    a=b;
			    b=c;
			}

		
	}


	public static void main(String[] args) {
		
		System.out.println("enter number: ");
		Scanner sc= new Scanner(System.in);
		int num= sc.nextInt();
		
		if(num>1)
			fibo(num);
			
		
		
		

	}

}
