package com.codegnan.controlstatements;

import java.util.Scanner;

public class ReverseOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number ");
		int n=sc.nextInt();
		int ans=0;
		while(n!=0) {
			int rem=n%10;
			 ans=ans*10+rem;
			 n/=10;
		}
		if(ans<0) {
			System.out.println(-(ans));
		}else {
			System.out.println(ans);
		}
        sc.close();
	}

}
