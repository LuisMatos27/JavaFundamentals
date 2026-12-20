package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex08PurchaseCheapestProduct {

	public static void main(String[] args) {
		/* This program should ask the users for 3 product prices and figure which is the cheapest and
		 * advise the user to buy it*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the name of the first product:");
		String firstProduct = scan.nextLine();
		System.out.println("Type the price of the first product:");
		double firstProductPrice = scan.nextDouble();
		
		scan.nextLine();//Buffer issues since the enter key is not read by scan.nextInt(), this line will read it 

		System.out.println("Type the name of the second product:");
		String secondProduct = scan.nextLine();
		System.out.println("Type the price of the second product:");
		double secondProductPrice = scan.nextDouble();
		
		scan.nextLine();//Buffer issues since the enter key is not read by scan.nextInt(), this line will read it 
		
		System.out.println("Type the name of the third product:");
		String thirdProduct = scan.nextLine();
		System.out.println("Type the price of the first product:");
		double thirdProductPrice = scan.nextDouble();
		
		
		
		//logic for the lowest , has to be another if so both run 
		
		if(firstProductPrice < secondProductPrice && firstProductPrice < thirdProductPrice) {
			System.out.println("You should buy the " + firstProduct + " since is the cheapest");
		}else if (secondProductPrice < firstProductPrice && secondProductPrice < thirdProductPrice) {
			System.out.println("You should buy the " + secondProduct + " since is the cheapest");
		}else {
			System.out.println("You should buy the " + thirdProduct + " since is the cheapest");
		}
		
		scan.close();

	}

}
