package com.codegnan.controlstatements;

import java.util.Scanner;

public class Example2Switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int bill=0;
		int q=0;
		int choice=0;
		int c=0;
		do {
		System.out.println("**********CANTEEN MENU***********");
		System.out.println("1.View Menu");
		System.out.println("2.Order Items");
		System.out.println("3.View Bill");
		System.out.println("4.Checkout and Exit");
		System.out.println("Enter your choice");
		 choice=sc.nextInt();
		switch(choice) {
		case 1:
			System.out.println("**********MENU***********");
			System.out.println("1.Tea-10rs");
			System.out.println("2.Coffee-15rs");
			System.out.println("3.Samosa-20rs");
			/*System.out.println("Enter you choice");
			 c=sc.nextInt();
			switch(c) {
		case 1:
			System.out.println("Thankyou for Choosing Tea");
			System.out.println("Plese enter the quantity(no.of samosas you want) :");
			q=sc.nextInt();
			 bill=q*10;
			 System.out.println("Your Tea bill is: "+bill);
			break;
		case 2:
			System.out.println("Thankyou for Choosing Coffee");
			System.out.println("Plese enter the quantity(no.of samosas you want) :");
			  q=sc.nextInt();
			 bill=q*20;
			 System.out.println("Your Coffee bill is: "+bill);
			 break;
		case 3:
			System.out.println("Thankyou for Choosing Samosa");
			System.out.println("Plese enter the quantity(no.of samosas you want) :");
			  q=sc.nextInt();
			 bill=q*20;
			 System.out.println("Your Samosa bill is: "+bill);
			 break;
		
		}*/
			break;
		case 2:
			System.out.println("Enter item to order(1-3): ");
			c=sc.nextInt();
			if(c==1) {
				System.out.println("Plese enter the quantity: ");
				q=sc.nextInt();
				 /*bill=q*10;
				 System.out.println("Your Tea bill is: "+bill);*/
				System.out.println(q+"Tea(s) added");
			}
		else if(c==2) {
			System.out.println("Plese enter the quantity: ");
			q=sc.nextInt();
			 /*bill=q*10;
			 System.out.println("Your Tea bill is: "+bill);*/
			System.out.println(q+"Coffee(s) added");
		}else {
			System.out.println("Plese enter the quantity: ");
			q=sc.nextInt();
			 /*bill=q*10;
			 System.out.println("Your Tea bill is: "+bill);*/
			System.out.println(q+"Samosa(s) added");
		}
			break;
		case 3:
			System.out.println("---BILL----");
			if(c==1) {
				 bill=q*10;
				 System.out.println("Your Tea bill is: "+bill);
				 System.out.println("Tax(5%)=1.5 rs");
				 double total=bill+1.5;
				 System.out.println("Total= "+total);
			}else if(c==2) {
				 bill=q*15;
				 System.out.println("Your coffee bill is: "+bill);
				 System.out.println("Tax(5%)=1.5 rs");
				 double total=bill+1.5;
				 System.out.println("Total= "+total);
			}else if(c==3) {
				 bill=q*20;
				 System.out.println("Your samosa bill is: "+bill);
				 System.out.println("Tax(5%)=1.5 rs");
				 double total=bill+1.5;
				 System.out.println("Total= "+total);
			}
			break;
		case 4:
			System.out.println("Thankyou for visiting !");
			default:
				System.out.println("Invalid choice");
		}
		}while(choice!=0);

	}

}
