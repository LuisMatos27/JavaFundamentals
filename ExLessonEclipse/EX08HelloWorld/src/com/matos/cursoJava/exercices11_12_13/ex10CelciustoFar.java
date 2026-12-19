package com.matos.cursoJava.exercices11_12_13;
import java.util.Scanner;

public class ex10CelciustoFar {
	public static void main(String[] args) {
		/* This program has to ask for your temperature celcius and convert it to farenheit
		 * using the formula f=(C * 9 / 5) + 32 */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Celsius temperature: ");
		double celciusTemp = scan.nextDouble();
		
		
		double farenheitTemperature =  celciusTemp * 9 / 5 + 32;
		
		System.out.println("Farenheit Temperature is: " + farenheitTemperature);
		
		scan.close();

	}


}
