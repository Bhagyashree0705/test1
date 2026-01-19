package test1;

import java.util.Scanner;

public class oddno {
	
	public static void oddrange(int s,int e) {
		
		int n=0;
		boolean b=oddnos(n);
		if(b=false)
			s=s+1;
		for(int i=s;i<=e;i+=2)
			System.out.println(i);
		
		
		
	}
	
	public static boolean oddnos(int n) {
		return n%2!=0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int s=sc.nextInt();
		int e= sc.nextInt();
		
		oddrange(s,e);
		
		
		

	}

}
