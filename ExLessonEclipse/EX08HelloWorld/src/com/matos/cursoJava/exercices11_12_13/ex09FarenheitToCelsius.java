package com.matos.cursoJava.exercices11_12_13;

import java.util.Scanner;

public class ex09FarenheitToCelsius {

	public static void main(String[] args) {
		/* This program has to ask for your temperature farenheit and convert it to celsius
		 * using the formula c=(5*(f-32)/9) */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Farenheit temperature: ");
		double farTemp = scan.nextDouble();
		
		
		double celsiusTemperature = 5 * (farTemp - 32)/9;
		
		System.out.println("Celsius Temperature is: " + celsiusTemperature);
		
		scan.close();

	}

}
