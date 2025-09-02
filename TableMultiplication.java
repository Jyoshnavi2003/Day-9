package com.codegnan.controlstatements;

import java.util.Scanner;

public class TableMultiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number ");
        int num=sc.nextInt();
        int res=0;
        for(int i=1;i<=20;i++) {
        	res=num*i;
        	System.out.println(num+"*"+i+"="+res);
        	
        }
	}

}
