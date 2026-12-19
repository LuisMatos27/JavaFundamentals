package com.matos.cursoJava.exercices11_12_13;
import java.util.Scanner;

public class ex13IdealWeightExtended {

	public static void main(String[] args) {
		/* This program calculates the ideal weight whether if men ,women and
		 * also tell you if you are above weight*/
		double idealWeight = 0;
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter your height ");
		double height = scan.nextDouble();
		
		System.out.println("Enter your sex[M/F]: ");
		String sex = scan.next();
		
		//Equals was used since were using a string and we need
		//to compare the content of both object created when the user types m at the keyboard
		// and when were comparing sex to "M" or "m" that became an object also with 
		//different references athouggh the content is the same so equals works
		if(sex.equals("M") || sex.equals("m")) {
			idealWeight = 72.7 * height - 58;
		}else {
			idealWeight = 62.1 * height - 44.7;
		}
		
		System.out.println("Enter your weight ");
		double weight = scan.nextDouble();
		
		if(weight > idealWeight) {
			System.out.println("You´re overweight");
		}else if(weight < idealWeight) {
			System.out.println("You´re underweight");
		}else {
			System.out.println("Fine Weight!t");
		}
		
		
		
		System.out.println("Your ideal weight is: " + idealWeight);
		
		scan.close();

	}

}
