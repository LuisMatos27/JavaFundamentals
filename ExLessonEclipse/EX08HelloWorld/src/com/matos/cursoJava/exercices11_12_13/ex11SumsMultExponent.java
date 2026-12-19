package com.matos.cursoJava.exercices11_12_13;

import java.util.Scanner;

public class ex11SumsMultExponent {

	public static void main(String[] args) {
		/* This program has the objective to ask the user 2 integers and a real number and show
		 * several results with them */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the first number: ");
		int firstNumber = scan.nextInt();
		
		System.out.println("Type the second number: ");
		int secondNumber = scan.nextInt();
		
		System.out.println("Type the third number(real): ");
		double thirdNumber = scan.nextDouble();
		
		//calculating the product of the first number double with the half of the second
		double firstResult = (firstNumber * 2) * (secondNumber / 2);
		//calculating the sum of the first number tripled with the third number
		double secondResult = (firstNumber * 3) + thirdNumber;
		//calculating the third number elevated to the cube
		double thirdResult = thirdNumber * thirdNumber * thirdNumber;
		
		System.out.println("Product of the first number double with the half of the second: " + firstResult);
		System.out.println("The sum of the first number tripled with the third number: " + secondResult);
		System.out.println("Third number elevated to the cube: " + thirdResult);
		
		scan.close();

	}

}
